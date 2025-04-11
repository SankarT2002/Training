function findgrade(mark) {
  let grade;
  switch (true) {
    case mark >= 90 && mark <= 100:
      grade = "A";
      break;

    case mark >= 80 && mark <= 89:
      grade = "B";
      break;

    case mark >= 70 && mark <= 79:
      grade = "C";
      break;

    case mark >= 60 && mark <= 69:
      grade = "D";
      break;

    case mark <= 59 && mark >= 0:
      grade = "Fail";
      break;

    default:
      grade = "Absent";
  }
  return grade;
}

let a = prompt("Enter your score:");
console.log(a);
a = Number(a);
console.log(a);
console.log("Grade: " + findgrade(a));
