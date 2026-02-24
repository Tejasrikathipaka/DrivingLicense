package com.example.voltadriver

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import java.text.SimpleDateFormat
import java.util.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDocked(
    selectedDate: Long? = null,
    onDateSelected: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    var show by remember { mutableStateOf(false) }

    val cal = Calendar.getInstance().apply { add(Calendar.YEAR, -18) }
    val maxDate = cal.timeInMillis

    val state = rememberDatePickerState(
        initialSelectedDateMillis = selectedDate,
        yearRange = 1900..cal.get(Calendar.YEAR),
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long) =
                utcTimeMillis <= maxDate
        }
    )

    val formatted = selectedDate?.let {
        SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()).format(Date(it))
    } ?: ""

    OutlinedTextField(
        value = formatted,
        onValueChange = {},
        label = { Text("Date of Birth", color = Color.Black) },
        readOnly = true,
        trailingIcon = {
            IconButton(onClick = { show = true }) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = null,
                    tint = Color.Black
                )
            }
        },
        modifier = modifier,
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

    if (show) {
        DatePickerDialog(
            onDismissRequest = { show = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let(onDateSelected)
                    show = false
                }) { Text("OK", color = Color.White) }
            },
            dismissButton = {
                TextButton(onClick = { show = false }) {
                    Text("Cancel", color = Color.White)
                }
            }
        ) {
            DatePicker(
                state = state,
                showModeToggle = false
            )
        }
    }
}
