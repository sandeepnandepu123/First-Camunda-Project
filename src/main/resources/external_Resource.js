print("Hello, From external resource file !");
var name = "sandeep";

var age = execution.getVariable(age);
execution.setVariable("Name",name);
execution.setVariable("Department","IT");

print("Print My Age: "+ age);
if (age === null) {
  execution.setVariable("Age", "25");
}