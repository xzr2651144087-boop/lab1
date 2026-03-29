function getElement(id) {
    return document.getElementById(id);
}

function setText(id, message) {
    const element = getElement(id);
    if (element) {
        element.textContent = message;
    }
}

function setLoading(buttonId, resultId, message) {
    const button = getElement(buttonId);
    if (button) {
        button.disabled = true;
    }
    if (resultId && message) {
        setText(resultId, message);
    }
}

function clearLoading(buttonId) {
    const button = getElement(buttonId);
    if (button) {
        button.disabled = false;
    }
}

async function requestJson(url, params) {
    const query = new URLSearchParams(params).toString();
    const response = await fetch(query ? `${url}?${query}` : url, {
        method: "GET",
        headers: {
            "Accept": "application/json"
        }
    });

    if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
    }

    return response.json();
}

async function compareAge() {
    const id1 = getElement("layerId1")?.value.trim() || "";
    const id2 = getElement("layerId2")?.value.trim() || "";
    setLoading("compareAgeBtn", "layerResult", "正在比较年龄...");

    try {
        const data = await requestJson("/layer/compare", {id1, id2});
        setText("layerResult", data.message || "比较完成");
    } catch (error) {
        setText("layerResult", `比较失败：${error.message}`);
    } finally {
        clearLoading("compareAgeBtn");
    }
}

async function runFilter() {
    const value = getElement("filterValue")?.value || "";
    const filter1 = Boolean(getElement("useFilter1")?.checked);
    const filter2 = Boolean(getElement("useFilter2")?.checked);
    setLoading("runFilterBtn", "filterResult", "正在过滤...");

    try {
        const data = await requestJson("/filter/do", {value, filter1, filter2});
        setText("filterResult", `过滤结果：${data.result || ""}`);
    } catch (error) {
        setText("filterResult", `过滤失败：${error.message}`);
    } finally {
        clearLoading("runFilterBtn");
    }
}

function renderCars(cars) {
    const list = getElement("dealerCarList");
    if (!list) {
        return;
    }

    list.innerHTML = "";
    if (!cars || cars.length === 0) {
        list.innerHTML = '<div class="empty">暂无车辆信息</div>';
        return;
    }

    cars.forEach((car) => {
        const item = document.createElement("div");
        item.className = "car-item";

        const meta = document.createElement("div");
        meta.className = "car-meta";
        meta.innerHTML = `<strong>品牌：</strong>${car.brand}<br><strong>价格：</strong>${car.price}`;

        const button = document.createElement("button");
        button.type = "button";
        button.textContent = "删除";
        button.addEventListener("click", () => deleteCar(car.brand));

        item.appendChild(meta);
        item.appendChild(button);
        list.appendChild(item);
    });
}

async function refreshCars() {
    const list = getElement("dealerCarList");
    if (!list) {
        return;
    }

    list.innerHTML = '<div class="empty">正在加载车辆列表...</div>';
    const refreshButton = getElement("refreshCarsBtn");
    if (refreshButton) {
        refreshButton.disabled = true;
    }

    try {
        const data = await requestJson("/proxy/list", {});
        renderCars(data.cars || []);
    } catch (error) {
        list.innerHTML = `<div class="empty">车辆列表加载失败：${error.message}</div>`;
    } finally {
        if (refreshButton) {
            refreshButton.disabled = false;
        }
    }
}

async function saveCar() {
    const brand = getElement("dealerBrand")?.value.trim() || "";
    const price = getElement("dealerPrice")?.value.trim() || "";
    setLoading("addDealerCarBtn", "proxyResult", "正在登记车辆...");

    try {
        const data = await requestJson("/proxy/regist", {brand, price});
        setText("proxyResult", data.message || "提交成功");
        if (getElement("dealerBrand")) {
            getElement("dealerBrand").value = "";
        }
        if (getElement("dealerPrice")) {
            getElement("dealerPrice").value = "";
        }
        await refreshCars();
    } catch (error) {
        setText("proxyResult", `提交失败：${error.message}`);
    } finally {
        clearLoading("addDealerCarBtn");
    }
}

async function deleteCar(brand) {
    setText("proxyResult", "正在删除车辆...");
    try {
        const data = await requestJson("/proxy/delete", {brand});
        setText("proxyResult", data.message || "删除成功");
        await refreshCars();
    } catch (error) {
        setText("proxyResult", `删除失败：${error.message}`);
    }
}

async function findCar() {
    const brand = getElement("userBrand")?.value.trim() || "";
    setLoading("findCarBtn", "proxyResult", "正在查询车辆...");

    try {
        const data = await requestJson("/proxy/find", {brand});
        setText("proxyResult", data.message || "查询完成");
    } catch (error) {
        setText("proxyResult", `查询失败：${error.message}`);
    } finally {
        clearLoading("findCarBtn");
    }
}

async function showUser() {
    const id = getElement("sid")?.value.trim() || "";
    setLoading("showUserBtn", null, null);
    setText("name", "姓名：正在查询...");
    setText("age", "年龄：正在查询...");

    try {
        const data = await requestJson("/user/showUser", {id});
        if (!data.found) {
            setText("name", "姓名：未找到该学号对应的用户");
            setText("age", "年龄：-");
            return;
        }
        setText("name", `姓名：${data.user.name}`);
        setText("age", `年龄：${data.user.age}`);
    } catch (error) {
        setText("name", `姓名：查询失败（${error.message}）`);
        setText("age", "年龄：-");
    } finally {
        clearLoading("showUserBtn");
    }
}

function bindClick(id, handler) {
    const element = getElement(id);
    if (element) {
        element.addEventListener("click", handler);
    }
}

document.addEventListener("DOMContentLoaded", () => {
    bindClick("compareAgeBtn", compareAge);
    bindClick("runFilterBtn", runFilter);
    bindClick("refreshCarsBtn", refreshCars);
    bindClick("addDealerCarBtn", saveCar);
    bindClick("findCarBtn", findCar);
    bindClick("showUserBtn", showUser);

    if (document.body.dataset.page === "proxy") {
        refreshCars();
    }
});
