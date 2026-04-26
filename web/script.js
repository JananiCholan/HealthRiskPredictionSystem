function predictRisk(){

let age=document.getElementById("age").value;
let bp=document.getElementById("bp").value;
let chol=document.getElementById("chol").value;

let risk="LOW";

if(age>50 || bp>140 || chol>240){
risk="HIGH";
}
else if(age>35 || bp>120){
risk="MEDIUM";
}

document.getElementById("result").innerHTML="Risk Level: "+risk;

}