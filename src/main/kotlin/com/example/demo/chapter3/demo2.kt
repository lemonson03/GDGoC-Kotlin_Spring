package com.example.demo.chapter3

class User(val id : Int, val name: String, val address: String)
fun saveUser(user : User){
fun validate(user: User, value: String, fieldName: String){
if(value.isEmpty()){
    throw IllegalArgumentException(
        "Can't save user ${user.id}: fieldName $fieldName"
    )
}
}
validate(user,user.name,"Name")
validate(user,user.address,"Address")

}