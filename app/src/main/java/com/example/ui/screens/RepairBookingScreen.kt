package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.RepairBookingState
import com.example.ui.theme.BorderHairline
import com.example.ui.theme.BorderInputLight
import com.example.ui.theme.DangerRed
import com.example.ui.theme.InkBody
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SurfaceCanvasWhite
import com.example.ui.theme.SurfacePageSoft
import com.example.ui.theme.TealPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepairBookingScreen(
    formState: RepairBookingState,
    phoneBrands: List<String>,
    repairTypes: List<String>,
    onUpdateForm: (
        fullName: String,
        phoneNumber: String,
        phoneBrand: String,
        phoneModel: String,
        repairType: String,
        problem: String
    ) -> Unit,
    onSubmit: (successMessage: String, validationError: String) -> Unit,
    onDismissMessage: () -> Unit
) {
    var brandExpanded by remember { mutableStateOf(false) }
    var repairTypeExpanded by remember { mutableStateOf(false) }

    val successText = stringResource(R.string.repair_received_message)
    val errorText = stringResource(R.string.repair_validation_error)

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = TealPrimary,
        unfocusedBorderColor = BorderInputLight,
        focusedTextColor = InkDark,
        unfocusedTextColor = InkDark
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfacePageSoft)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 750.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.booking_eyebrow),
                style = MaterialTheme.typography.labelSmall,
                color = TealPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.booking_title),
                style = MaterialTheme.typography.headlineMedium,
                color = InkDark,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.booking_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceCanvasWhite),
                border = BorderStroke(1.dp, BorderHairline)
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (formState.isError && formState.statusMessage != null) {
                        Text(
                            text = formState.statusMessage,
                            color = DangerRed,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    LabeledInputField(
                        label = stringResource(R.string.label_full_name),
                        value = formState.fullName,
                        placeholder = stringResource(R.string.hint_full_name),
                        testTag = "repair_full_name_input",
                        onValueChange = {
                            onUpdateForm(
                                it,
                                formState.phoneNumber,
                                formState.phoneBrand,
                                formState.phoneModel,
                                formState.repairType,
                                formState.problem
                            )
                        }
                    )

                    LabeledInputField(
                        label = stringResource(R.string.label_phone_number),
                        value = formState.phoneNumber,
                        placeholder = stringResource(R.string.hint_phone_number),
                        keyboardType = KeyboardType.Phone,
                        testTag = "repair_phone_number_input",
                        onValueChange = {
                            onUpdateForm(
                                formState.fullName,
                                it,
                                formState.phoneBrand,
                                formState.phoneModel,
                                formState.repairType,
                                formState.problem
                            )
                        }
                    )

                    Column {
                        Text(
                            text = stringResource(R.string.label_phone_brand),
                            style = MaterialTheme.typography.labelLarge,
                            color = InkBody
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        ExposedDropdownMenuBox(
                            expanded = brandExpanded,
                            onExpandedChange = { brandExpanded = it }
                        ) {
                            OutlinedTextField(
                                value = formState.phoneBrand,
                                onValueChange = {},
                                readOnly = true,
                                placeholder = {
                                    Text(
                                        stringResource(R.string.hint_phone_brand),
                                        color = InkMuted
                                    )
                                },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = brandExpanded)
                                },
                                colors = fieldColors,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .testTag("repair_brand_dropdown")
                            )
                            ExposedDropdownMenu(
                                expanded = brandExpanded,
                                onDismissRequest = { brandExpanded = false },
                                modifier = Modifier.background(SurfaceCanvasWhite)
                            ) {
                                phoneBrands.forEach { brand ->
                                    DropdownMenuItem(
                                        text = { Text(brand, color = InkDark) },
                                        onClick = {
                                            onUpdateForm(
                                                formState.fullName,
                                                formState.phoneNumber,
                                                brand,
                                                formState.phoneModel,
                                                formState.repairType,
                                                formState.problem
                                            )
                                            brandExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    LabeledInputField(
                        label = stringResource(R.string.label_phone_model),
                        value = formState.phoneModel,
                        placeholder = stringResource(R.string.hint_phone_model),
                        testTag = "repair_phone_model_input",
                        onValueChange = {
                            onUpdateForm(
                                formState.fullName,
                                formState.phoneNumber,
                                formState.phoneBrand,
                                it,
                                formState.repairType,
                                formState.problem
                            )
                        }
                    )

                    Column {
                        Text(
                            text = stringResource(R.string.label_repair_type),
                            style = MaterialTheme.typography.labelLarge,
                            color = InkBody
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        ExposedDropdownMenuBox(
                            expanded = repairTypeExpanded,
                            onExpandedChange = { repairTypeExpanded = it }
                        ) {
                            OutlinedTextField(
                                value = formState.repairType,
                                onValueChange = {},
                                readOnly = true,
                                placeholder = {
                                    Text(
                                        stringResource(R.string.hint_repair_type),
                                        color = InkMuted
                                    )
                                },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = repairTypeExpanded)
                                },
                                colors = fieldColors,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .testTag("repair_type_dropdown")
                            )
                            ExposedDropdownMenu(
                                expanded = repairTypeExpanded,
                                onDismissRequest = { repairTypeExpanded = false },
                                modifier = Modifier.background(SurfaceCanvasWhite)
                            ) {
                                repairTypes.forEach { type ->
                                    DropdownMenuItem(
                                        text = { Text(type, color = InkDark) },
                                        onClick = {
                                            onUpdateForm(
                                                formState.fullName,
                                                formState.phoneNumber,
                                                formState.phoneBrand,
                                                formState.phoneModel,
                                                type,
                                                formState.problem
                                            )
                                            repairTypeExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Column {
                        Text(
                            text = stringResource(R.string.label_problem),
                            style = MaterialTheme.typography.labelLarge,
                            color = InkBody
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = formState.problem,
                            onValueChange = {
                                onUpdateForm(
                                    formState.fullName,
                                    formState.phoneNumber,
                                    formState.phoneBrand,
                                    formState.phoneModel,
                                    formState.repairType,
                                    it
                                )
                            },
                            placeholder = {
                                Text(stringResource(R.string.hint_problem), color = InkMuted)
                            },
                            minLines = 4,
                            maxLines = 6,
                            colors = fieldColors,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("repair_problem_input")
                        )
                    }

                    Button(
                        onClick = { onSubmit(successText, errorText) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("repair_submit_button"),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TealPrimary,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.submit_repair_request),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    if (!formState.isError && formState.statusMessage != null) {
        AlertDialog(
            onDismissRequest = onDismissMessage,
            title = { Text(stringResource(R.string.booking_eyebrow)) },
            text = { Text(formState.statusMessage) },
            confirmButton = {
                TextButton(
                    onClick = onDismissMessage,
                    modifier = Modifier.testTag("repair_confirmation_ok_button")
                ) {
                    Text(stringResource(R.string.action_ok))
                }
            }
        )
    }
}

@Composable
private fun LabeledInputField(
    label: String,
    value: String,
    placeholder: String,
    testTag: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    onValueChange: (String) -> Unit
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = InkBody
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = { Text(placeholder, color = InkMuted) },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = TealPrimary,
                unfocusedBorderColor = BorderInputLight,
                focusedTextColor = InkDark,
                unfocusedTextColor = InkDark
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag)
        )
    }
}
