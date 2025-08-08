
function loadCourses() {
  fetch("http://localhost:8080/api/courses")
    .then(res => res.json())
    .then(data => {
      const list = document.getElementById("course-list");
      list.innerHTML = "";
      data.forEach(course => {
        const li = document.createElement("li");
        li.textContent = course.name + " - " + course.description;
        list.appendChild(li);
      });
    });
}
