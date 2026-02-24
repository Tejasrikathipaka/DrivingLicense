package com.example.voltadriver


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondScreen(navController: NavController?, viewModel: LicenseViewModel) {

    val scrollState = rememberScrollState()
    val license = viewModel.licenseInfo.value


    val isFormValid =
        license.licenseNumber.isNotBlank() &&
                license.dateOfBirth != null &&
                license.frontImageUri != null &&
                license.backImageUri != null

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            Surface(color = Color.White, tonalElevation = 8.dp) {
                Button(
                    onClick = { navController?.navigate("ThirdScreen") },
                    enabled = isFormValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(55.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFormValid) Color(0xFF2E7D32) else Color.Gray
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Next",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .padding(top = 50.dp)
        ) {

            // Back arrow
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .clickable { navController?.popBackStack() }
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Back",
                    modifier = Modifier.size(28.dp)
                )
            }

            Text(
                text = "Upload a photo of your Driving License",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Regulations require you to upload a driving license number.",
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(16.dp))


            OutlinedTextField(
                value = license.licenseNumber,
                onValueChange = { input ->
                    val upper = input.uppercase()
                    if (upper.length > 16) return@OutlinedTextField
                    val filtered = buildString {
                        upper.forEachIndexed { index, char ->
                            when {
                                index < 2 && char.isLetter() -> append(char)
                                index in 2..15 && char.isDigit() -> append(char)
                            }
                        }
                    }
                    viewModel.updateLicenseNumber(filtered)

                },
                label = { Text("Enter Driving License number") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Black,
                    unfocusedBorderColor = Color.Black,
                    focusedLabelColor = Color.Black,
                    unfocusedLabelColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(16.dp))


            DatePickerDocked(
                selectedDate = license.dateOfBirth,
                onDateSelected = { selectedMillis ->
                    viewModel.updateDateOfBirth(selectedMillis)
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))


            LicenseUploadCard(
                title = "Front Side",
                onImageSelected = { uri -> viewModel.updateFrontImage(uri) }
            )

            Spacer(modifier = Modifier.height(16.dp))


            LicenseUploadCard(
                title = "Back Side",
                onImageSelected = { uri -> viewModel.updateBackImage(uri) }
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SecondScreenPreview() {
    SecondScreen(
        navController = null,
        viewModel = viewModel()
    )
}