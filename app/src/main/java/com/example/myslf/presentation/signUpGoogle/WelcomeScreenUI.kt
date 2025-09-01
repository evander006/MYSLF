package com.example.myslf.presentation.signUpGoogle

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myslf.R
import com.example.myslf.core.theme.Urbanist
import com.example.myslf.presentation.signUpGoogle.AuthViewModel.AuthState
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException


@Composable
fun WelcomeScreen(
    paddingValues: PaddingValues,
    viewModel: AuthViewModel = hiltViewModel(),
    goToStartOnBoardingUI:()-> Unit
//    onGoogleClick: () -> Unit,
//    onAppleClick: () -> Unit,
//    onLoginLaterClick: () -> Unit,
) {
    val authState by viewModel.authState.collectAsState()
    val context= LocalContext.current
    val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
        .requestIdToken(context.getString(R.string.default_web_client_id))
        .requestEmail()
        .build()

    val googleSignInClient = GoogleSignIn.getClient(context, gso)
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            account?.idToken?.let {
                viewModel.signUpUser(it)
            }
        } catch (e: ApiException) {
            // Handle error
        }
    }

    LaunchedEffect(authState) {
        if (authState is AuthState.Success){
            goToStartOnBoardingUI()
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFFFF5F5)), // светлый фон ,
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(modifier = Modifier.height(36.dp))
            // Заголовок
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Our AI gets smarter every day — thanks to",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    fontFamily = Urbanist
                )
                Text(
                    text = "100,000+ users",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF999999),
                    textAlign = TextAlign.Center,
                    fontFamily = Urbanist
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Personalized workouts, meals, and recovery — designed to support your body and mind.",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    fontFamily = Urbanist,
                    fontWeight = FontWeight.Normal
                )
            }

            // Изображение (заменишь на своё)
            Image(
                painter = painterResource(id = R.drawable.welcome_img),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            // Подпись
            Text(
                text = "Your coach is ready — are you?",
                fontSize = 16.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                fontFamily = Urbanist,
                fontWeight = FontWeight.Normal
            )

            // Кнопки авторизации
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
                ) {
                    Button(
                        onClick = {
                            googleSignInClient.signOut().addOnCompleteListener {
                                launcher.launch(googleSignInClient.signInIntent)
                            }},
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.google),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = Modifier.sizeIn(minWidth = 24.dp, minHeight = 24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Google", fontSize = 16.sp, color = Color.White,fontFamily = Urbanist,fontWeight = FontWeight.Bold)

                    }
                    Button(
                        onClick = {
                            //onAppleClick
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.apple),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = Modifier.sizeIn(minWidth = 24.dp, minHeight = 24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Apple", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold, fontFamily = Urbanist)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text("OR",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    fontFamily = Urbanist
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextButton(
                    onClick = { /*onLoginLaterClick*/ },
                    modifier = Modifier
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = Color.White // background color
                    ),
                ) {
                    Text(
                        text = "Login Later",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Urbanist,
                        fontSize = 16.sp
                    )
                }


                Spacer(modifier = Modifier.height(8.dp))

                // Privacy и Terms
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = false,
                        onCheckedChange = {},
                        colors = CheckboxDefaults.colors(checkedColor = Color.Black)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        buildAnnotatedString {
                            append("By continuing, you agree to our ")
                            withStyle(style = SpanStyle(color = Color.Red)) {
                                append("Privacy Policy")
                            }
                            append(" and ")
                            withStyle(style = SpanStyle(color = Color.Red)) {
                                append("Terms")
                            }
                        },
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        fontFamily = Urbanist
                    )
                }

            }

        }
        if (authState is AuthState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)), // затемнение
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()

            }
        }
    }
    if (authState is AuthState.Error) {
        Toast.makeText(
            context,
            "Error: ${(authState as AuthState.Error).message}",
            Toast.LENGTH_SHORT
        ).show()
    }

}

//@Preview
//@Composable
//fun WelcomeScreenPreview(){
//    WelcomeScreen()
//}