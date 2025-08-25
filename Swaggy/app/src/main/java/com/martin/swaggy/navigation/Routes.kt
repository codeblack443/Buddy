package com.martin.swaggy.navigation

const val ROOT_HOME = "home"
const val ROOT_ABOUT = "about"
const val ROOT_CONTACT = "contact"
const val ROOT_ITEM = "item"
const val ROOT_CATEGORY = "category"
const val ROOT_SPLASH = "Splash"
const val ROOT_SCAFFOLD = "Scaffold"
const val ROOT_DETAIL = "Detail"
const val ROOT_INTENT = "Intent"
const val ROOT_DASHBOARD = "Dashboard"
const val ROOT_DASHBOARD2 = "Dashboard2"
const val ROOT_Form = "Form"

//Auth
const val ROUT_REGISTER= "register"
const val ROUT_LOGIN= "login"

//Crud -Products
const val ROUT_ADD_PRODUCT = "add_product"
const val ROUT_PRODUCT_LIST = "product_list"
const val ROUT_EDIT_PRODUCT = "edit_product/{productId}"

// ✅ Helper function for navigation
fun editProductRoute(productId: Int) = "edit_product/$productId"