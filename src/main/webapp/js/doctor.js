document.addEventListener("DOMContentLoaded", function () {

    function validateFormInput(values) {
        const x = values.x;
        const y = values.y;
        const r = values.r;
        const errorDiv = document.getElementById("error");

        // TODO переделать под вариант !!!

        if (x < -5 || x > 5) {
            errorDiv.hidden = false;
            errorDiv.textContent = "X должен быть из отрезка от -5 до 5";
            return;
        }

        if (y < -5 || y > 5) {
            errorDiv.hidden = false;
            errorDiv.textContent = "Y должен быть из отрезка от -5 до 5";
            return;
        }
        if (r < 1 || r > 5) {
            errorDiv.hidden = false;
            errorDiv.textContent = "R должен быть из отрезка от 1 до 5 и целым";
            return;
        }
    }

    function handleClick(event) {
        const svg = document.getElementById("area");
        const point = svg.createSVGPoint();
        point.x = event.clientX;
        point.y = event.clientY;
        const coords = point.matrixTransform(svg.getScreenCTM().inverse());

        const r = document.getElementById("radius").value;
        let x = (coords.x - 250) / 33;
        let y = (250 - coords.y) / 33;

        console.log(x, y, r);

        // время
        const clickTime = new Date();
        console.log(`Click Time: ${clickTime}`);

        validateFormInput({x: x, y: y.toFixed(2), r: r});


        // TODO переделать под вариант!!!

        document.getElementById("xCoord").value = x;
        document.getElementById("yCoord").value = y;
        document.getElementById("radius").value = r;

        const startTime = performance.now();

        // id'шник h:form : id'шник h:commandButton
        document.getElementById("coordinatesForm:submit").click();
    }

    let allowAjaxRequest = false;

    window.validateAndSubmitForm = function () {
        const form = document.getElementById("coordinatesForm");
        const formData = new FormData(form);
        const values = {
            x: formData.get('coordinatesForm:xCoord'),
            y: formData.get('coordinatesForm:yCoord'),
            r: formData.get('coordinatesForm:radius'),
            clickTime: new Date().toLocalString()
        };

        console.log(formData.get('coordinatesForm:xCoord'), formData.get('coordinatesForm:yCoord'), formData.get('coordinatesForm:radius'));
        console.log(values.clickTime);

        validateFormInput(values);
        const errorDiv = document.getElementById("error");

        //setTimeout(5000);

        if (!errorDiv.hidden) {
            allowAjaxRequest = false;
            return false;
        } else {
            allowAjaxRequest = true;
            return true;
        }
    }


    // Привязываем обработчик события для клика по SVG
    document.getElementById("area").addEventListener("click", handleClick);

// TODO переделать под вариант!!!

    // Обновление графика при изменении R
    let radius = document.getElementById("radius"); // todo problem
    if (radius) {
        updateGraph(radius);
    }

    function updateGraph(r) {
        const scaleFactor = r / 3;

        document.getElementById("rect").setAttribute("width", 100 * scaleFactor);
        document.getElementById("rect").setAttribute("height", 50 * scaleFactor);
        document.getElementById("rect").setAttribute("x", 250 - 100 * scaleFactor);
        document.getElementById("rect").setAttribute("y", 250);


        document.getElementById("quarter-circle").setAttribute("d", `M 250 250 L 250 ${250 - 50 * scaleFactor} A 100 100 0 0 1 ${250 + 50 * scaleFactor} 250`);

        document.getElementById("triangle").setAttribute("points", `250,250 250,${250 - 50 * scaleFactor} ${250 - 50 * scaleFactor},250`);

        document.getElementById("mark-neg-rx").setAttribute("x1", 250 - 100 * scaleFactor);
        document.getElementById("mark-neg-rx").setAttribute("x2", 250 - 100 * scaleFactor);

        document.getElementById("mark-rx").setAttribute("x1", 250 + 100 * scaleFactor);
        document.getElementById("mark-rx").setAttribute("x2", 250 + 100 * scaleFactor);

        document.getElementById("mark-ry").setAttribute("y1", 250 - 100 * scaleFactor);
        document.getElementById("mark-ry").setAttribute("y2", 250 - 100 * scaleFactor);

        document.getElementById("mark-neg-ry").setAttribute("y1", 250 + 100 * scaleFactor);
        document.getElementById("mark-neg-ry").setAttribute("y2", 250 + 100 * scaleFactor);

        document.getElementById("label-neg-rx").setAttribute("x", 250 - 120 * scaleFactor);
        document.getElementById("label-rx").setAttribute("x", 250 + 103 * scaleFactor);

        document.getElementById("label-neg-ry").setAttribute("y", 250 + 110 * scaleFactor);
        document.getElementById("label-ry").setAttribute("y", 250 - 96 * scaleFactor);
    }



    function drawPoints() {
        console.log("drawPoints called");
        const svg = document.getElementById("area");
        // Очищаем старые точки перед отрисовкой новых
        svg.querySelectorAll(".data-point").forEach(point => point.remove());

        // Находим все точки в #points-data
        const points = document.querySelectorAll("#points-data .point");

        points.forEach(point => {
            // Извлекаем данные из атрибутов
            const x = parseFloat(point.getAttribute("data-x"));
            const y = parseFloat(point.getAttribute("data-y"));
            const result = point.getAttribute("data-result") === "true";

            // Преобразуем координаты для SVG-системы (центр 250,250 и масштаб)
            const svgX = 250 + x * 33;
            const svgY = 250 - y * 33;

            // Создаем круг для точки
            const circle = document.createElementNS("http://www.w3.org/2000/svg", "circle");
            circle.setAttribute("cx", svgX);
            circle.setAttribute("cy", svgY);
            circle.setAttribute("r", 2);
            circle.setAttribute("fill", result ? "green" : "red");
            circle.classList.add("data-point");

            // Добавляем точку на svg
            svg.appendChild(circle);
        });
    }


    const resultElement = document.getElementById("results-div");
    if (resultElement) {
        const observer = new MutationObserver(function () {
            drawPoints();
        });

        observer.observe(resultElement, {
            childList: true,
            subtree: true
        });
    }

    drawPoints(); // Изначальная отрисовка точек
});