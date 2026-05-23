 package com.example.phoneshow.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.phoneshow.navigation.Routes
import com.example.phoneshow.ui.theme.*
import com.example.phoneshow.ui.theme.PrimaryBlue
import com.example.phoneshow.ui.theme.TextDark
import com.example.phoneshow.R


@Composable
fun LoginScreen(navController: NavController) {
    var email    by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passVisible by remember { mutableStateOf(false) }
    var emailError   by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }

    fun validate(): Boolean {
        var valid = true
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError = "بريد إلكتروني غير صحيح"; valid = false
        } else emailError = ""
        if (password.length < 6) {
            passwordError = "كلمة المرور يجب أن تكون 6 أحرف على الأقل"; valid = false
        } else passwordError = ""
        return valid
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement   = Arrangement.Center,
        horizontalAlignment   = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector        = Icons.Default.PhoneAndroid,
            contentDescription = null,
            tint               = PrimaryBlue,
            modifier           = Modifier.size(72.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text       = stringResource(R.string.login),
            fontSize   = 28.sp,
            fontWeight = FontWeight.Bold,
            color      = TextDark
        )
        Spacer(Modifier.height(32.dp))

        // Email Field
        OutlinedTextField(
            value         = email,
            onValueChange = { email = it },
            label         = { Text(stringResource(R.string.email)) },
            leadingIcon   = { Icon(Icons.Default.Email, null) },
            isError       = emailError.isNotEmpty(),
            supportingText = { if (emailError.isNotEmpty()) Text(emailError) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier      = Modifier.fillMaxWidth(),
            shape         = RoundedCornerShape(12.dp)
        )
        Spacer(Modifier.height(12.dp))

        // Password Field
        OutlinedTextField(
            value         = password,
            onValueChange = { password = it },
            label         = { Text(stringResource(R.string.password)) },
            leadingIcon   = { Icon(Icons.Default.Lock, null) },
            isError       = passwordError.isNotEmpty(),
            supportingText = { if (passwordError.isNotEmpty()) Text(passwordError) },
            visualTransformation = if (passVisible) VisualTransformation.None
            else PasswordVisualTransformation(),
            trailingIcon  = {
                IconButton(onClick = { passVisible = !passVisible }) {
                    Icon(
                        if (passVisible) Icons.Default.Visibility
                        else Icons.Default.VisibilityOff, null
                    )
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape    = RoundedCornerShape(12.dp)
        )
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                if (validate()) {
                    navController.navigate(Routes.PHONE_LIST)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(stringResource(R.string.login), fontSize = 18.sp)
        }
        Spacer(Modifier.height(16.dp))

        // To Register
        TextButton(onClick = { navController.navigate(Routes.REGISTER) }) {
            Text(stringResource(R.string.no_account), color = TextGray)
            Text(
                " " + stringResource(R.string.register),
                color      = PrimaryBlue,
                fontWeight = FontWeight.Bold
            )
        }
    }
}