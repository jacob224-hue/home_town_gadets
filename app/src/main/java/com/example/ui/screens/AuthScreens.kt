package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AuthUiState
import com.example.ui.theme.BorderHairline
import com.example.ui.theme.BorderInputLight
import com.example.ui.theme.DangerRed
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SuccessBg
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceCanvasWhite
import com.example.ui.theme.SurfacePageSoft
import com.example.ui.theme.TealPrimary

@Composable
fun LoginScreen(
    authState: AuthUiState,
    onLogin: (email: String, password: String, rememberMe: Boolean) -> Unit,
    onLogout: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    onCreateAccountClick: () -> Unit,
    onBackHomeClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(authState.rememberMe) }
    var showPassword by remember { mutableStateOf(false) }

    AuthCardContainer(
        subtitle = stringResource(R.string.login_subtitle)
    ) {
        AuthStatusBanner(authState)

        if (authState.currentUserEmail != null) {
            Text(
                text = "Signed in as ${authState.currentUserName ?: authState.currentUserEmail}",
                style = MaterialTheme.typography.titleMedium,
                color = InkDark,
                textAlign = TextAlign.Center
            )
            Text(
                text = authState.currentUserEmail,
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("logout_button")
            ) {
                Text("Logout")
            }
            TextButton(
                onClick = onBackHomeClick,
                modifier = Modifier.testTag("back_home_button")
            ) {
                Text(stringResource(R.string.back_to_home), color = InkMuted)
            }
        } else {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                singleLine = true,
                placeholder = { Text(stringResource(R.string.hint_email), color = InkMuted) },
                leadingIcon = {
                    Icon(Icons.Outlined.Mail, contentDescription = null, tint = TealPrimary)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = authFieldColors(),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("login_email_input")
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                singleLine = true,
                placeholder = { Text(stringResource(R.string.hint_password), color = InkMuted) },
                leadingIcon = {
                    Icon(Icons.Outlined.Lock, contentDescription = null, tint = TealPrimary)
                },
                trailingIcon = {
                    IconButton(
                        onClick = { showPassword = !showPassword },
                        modifier = Modifier.testTag("login_password_toggle")
                    ) {
                        Icon(
                            imageVector = if (showPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                            contentDescription = stringResource(R.string.cd_toggle_password),
                            tint = InkMuted
                        )
                    }
                },
                visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = authFieldColors(),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("login_password_input")
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = rememberMe,
                        onCheckedChange = { rememberMe = it },
                        colors = CheckboxDefaults.colors(checkedColor = TealPrimary),
                        modifier = Modifier.testTag("remember_me_checkbox")
                    )
                    Text(
                        text = stringResource(R.string.remember_me),
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkDark
                    )
                }

                TextButton(
                    onClick = onForgotPasswordClick,
                    modifier = Modifier.testTag("forgot_password_link")
                ) {
                    Text(
                        text = stringResource(R.string.forgot_password_link),
                        color = TealPrimary,
                        fontSize = 13.sp
                    )
                }
            }

            Button(
                onClick = { onLogin(email, password, rememberMe) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("login_submit_button"),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
            ) {
                Text(stringResource(R.string.btn_login), fontWeight = FontWeight.Bold)
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(R.string.no_account_prompt),
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted
                )
                TextButton(
                    onClick = onCreateAccountClick,
                    modifier = Modifier.testTag("go_to_register_link")
                ) {
                    Text(stringResource(R.string.create_account_link), color = TealPrimary)
                }
            }

            TextButton(
                onClick = onBackHomeClick,
                modifier = Modifier.testTag("login_back_home_button")
            ) {
                Text(stringResource(R.string.back_to_home), color = InkMuted)
            }
        }
    }
}

@Composable
fun RegisterScreen(
    authState: AuthUiState,
    onRegister: (
        fullName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ) -> Unit,
    onLoginClick: () -> Unit,
    onBackHomeClick: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var showConfirmPassword by remember { mutableStateOf(false) }

    AuthCardContainer(
        subtitle = stringResource(R.string.register_subtitle)
    ) {
        AuthStatusBanner(authState)

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_register_name), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Person, contentDescription = null, tint = TealPrimary)
            },
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("register_name_input")
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_email), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Mail, contentDescription = null, tint = TealPrimary)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("register_email_input")
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_register_phone), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Phone, contentDescription = null, tint = TealPrimary)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("register_phone_input")
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_create_password), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Lock, contentDescription = null, tint = TealPrimary)
            },
            trailingIcon = {
                IconButton(
                    onClick = { showPassword = !showPassword },
                    modifier = Modifier.testTag("register_password_toggle")
                ) {
                    Icon(
                        imageVector = if (showPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = stringResource(R.string.cd_toggle_password),
                        tint = InkMuted
                    )
                }
            },
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("register_password_input")
        )

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_confirm_password), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Lock, contentDescription = null, tint = TealPrimary)
            },
            trailingIcon = {
                IconButton(
                    onClick = { showConfirmPassword = !showConfirmPassword },
                    modifier = Modifier.testTag("register_confirm_password_toggle")
                ) {
                    Icon(
                        imageVector = if (showConfirmPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = stringResource(R.string.cd_toggle_password),
                        tint = InkMuted
                    )
                }
            },
            visualTransformation = if (showConfirmPassword) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("register_confirm_password_input")
        )

        Button(
            onClick = { onRegister(fullName, email, phone, password, confirmPassword) },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("register_submit_button"),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
        ) {
            Text(stringResource(R.string.btn_create_account), fontWeight = FontWeight.Bold)
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.have_account_prompt),
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted
            )
            TextButton(
                onClick = onLoginClick,
                modifier = Modifier.testTag("go_to_login_link")
            ) {
                Text(stringResource(R.string.login_link), color = TealPrimary)
            }
        }

        TextButton(
            onClick = onBackHomeClick,
            modifier = Modifier.testTag("register_back_home_button")
        ) {
            Text(stringResource(R.string.back_to_home), color = InkMuted)
        }
    }
}

@Composable
fun ForgotPasswordScreen(
    authState: AuthUiState,
    onSendResetLink: (String) -> Unit,
    onProceedToReset: () -> Unit,
    onLoginClick: () -> Unit
) {
    var email by remember { mutableStateOf("") }

    AuthCardContainer(
        subtitle = stringResource(R.string.forgot_title)
    ) {
        Text(
            text = stringResource(R.string.forgot_description),
            style = MaterialTheme.typography.bodyMedium,
            color = InkMuted,
            textAlign = TextAlign.Center
        )

        AuthStatusBanner(authState)

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_forgot_email), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Mail, contentDescription = null, tint = TealPrimary)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("forgot_email_input")
        )

        Button(
            onClick = { onSendResetLink(email) },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("send_reset_link_button"),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
        ) {
            Text(stringResource(R.string.btn_send_reset_link), fontWeight = FontWeight.Bold)
        }

        if (authState.resetLinkSent) {
            OutlinedButton(
                onClick = onProceedToReset,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("proceed_to_reset_button")
            ) {
                Text(stringResource(R.string.btn_continue_reset), color = TealPrimary)
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.remember_password_prompt),
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted
            )
            TextButton(
                onClick = onLoginClick,
                modifier = Modifier.testTag("forgot_back_to_login_link")
            ) {
                Text(stringResource(R.string.login_link), color = TealPrimary)
            }
        }
    }
}

@Composable
fun ResetPasswordScreen(
    authState: AuthUiState,
    onResetPassword: (newPassword: String, confirmPassword: String) -> Unit,
    onLoginClick: () -> Unit
) {
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }

    AuthCardContainer(
        subtitle = stringResource(R.string.reset_subtitle)
    ) {
        AuthStatusBanner(authState)

        OutlinedTextField(
            value = newPassword,
            onValueChange = { newPassword = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_new_password), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Lock, contentDescription = null, tint = TealPrimary)
            },
            trailingIcon = {
                IconButton(
                    onClick = { showPassword = !showPassword },
                    modifier = Modifier.testTag("reset_password_toggle")
                ) {
                    Icon(
                        imageVector = if (showPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = stringResource(R.string.cd_toggle_password),
                        tint = InkMuted
                    )
                }
            },
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reset_new_password_input")
        )

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            singleLine = true,
            placeholder = { Text(stringResource(R.string.hint_confirm_new_password), color = InkMuted) },
            leadingIcon = {
                Icon(Icons.Outlined.Lock, contentDescription = null, tint = TealPrimary)
            },
            trailingIcon = {
                IconButton(
                    onClick = { showConfirm = !showConfirm },
                    modifier = Modifier.testTag("reset_confirm_password_toggle")
                ) {
                    Icon(
                        imageVector = if (showConfirm) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = stringResource(R.string.cd_toggle_password),
                        tint = InkMuted
                    )
                }
            },
            visualTransformation = if (showConfirm) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = authFieldColors(),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reset_confirm_password_input")
        )

        Button(
            onClick = { onResetPassword(newPassword, confirmPassword) },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("reset_password_submit_button"),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
        ) {
            Text(stringResource(R.string.btn_reset_password), fontWeight = FontWeight.Bold)
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.remember_password_prompt),
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted
            )
            TextButton(
                onClick = onLoginClick,
                modifier = Modifier.testTag("reset_back_to_login_link")
            ) {
                Text(stringResource(R.string.login_link), color = TealPrimary)
            }
        }
    }
}

@Composable
private fun AuthCardContainer(
    subtitle: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfacePageSoft)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 440.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceCanvasWhite),
            border = BorderStroke(1.dp, BorderHairline)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = InkDark, fontWeight = FontWeight.Bold)) {
                            append(stringResource(R.string.brand_prefix))
                        }
                        withStyle(SpanStyle(color = TealPrimary, fontWeight = FontWeight.ExtraBold)) {
                            append(stringResource(R.string.brand_highlight))
                        }
                    },
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                content()
            }
        }
    }
}

@Composable
private fun AuthStatusBanner(authState: AuthUiState) {
    val msg = authState.statusMessage ?: return
    Surface(
        color = if (authState.isError) DangerRed.copy(alpha = 0.12f) else SuccessBg,
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = msg,
            color = if (authState.isError) DangerRed else SuccessGreen,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(12.dp)
        )
    }
}

@Composable
private fun authFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = TealPrimary,
    unfocusedBorderColor = BorderInputLight,
    focusedTextColor = InkDark,
    unfocusedTextColor = InkDark
)
