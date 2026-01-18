package com.xiaosong.student_041058923.cst8410_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.xiaosong.student_041058923.cst8410_lab1.screens.ChatDetailPage
import com.xiaosong.student_041058923.cst8410_lab1.screens.ChatPage
import com.xiaosong.student_041058923.cst8410_lab1.screens.LoginPage
import com.xiaosong.student_041058923.cst8410_lab1.screens.WelcomePage
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import com.xiaosong.student_041058923.cst8410_lab1.ui.theme.CST8410_lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CST8410_lab1Theme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("login") {
                            LoginPage(
                                onLoginClick = {
                                    navController.navigate("welcome")
                                }
                            )
                        }
                        composable("welcome") {
                            WelcomePage(
                                onChatClick = {
                                    navController.navigate("chat")
                                }
                            )
                        }
                        composable("chat") {
                            ChatPage(
                                onMessageClick = { message ->
                                    val encodedText = URLEncoder.encode(message.text, StandardCharsets.UTF_8.toString())
                                    navController.navigate("chatDetail/$encodedText/${message.type.name}")
                                }
                            )
                        }
                        composable(
                            route = "chatDetail/{messageText}/{messageType}",
                            arguments = listOf(
                                navArgument("messageText") { type = NavType.StringType },
                                navArgument("messageType") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            val messageText = java.net.URLDecoder.decode(
                                backStackEntry.arguments?.getString("messageText") ?: "",
                                StandardCharsets.UTF_8.toString()
                            )
                            val messageType = backStackEntry.arguments?.getString("messageType") ?: ""
                            ChatDetailPage(
                                messageText = messageText,
                                messageType = messageType,
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}