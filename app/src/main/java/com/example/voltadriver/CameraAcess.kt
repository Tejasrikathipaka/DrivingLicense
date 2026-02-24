package com.example.voltadriver

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import java.io.InputStream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LicenseUploadCard(title: String, onImageSelected: (Uri?) -> Unit) {
    val context = LocalContext.current
    var bitmap by remember { mutableStateOf<android.graphics.Bitmap?>(null) }
    var showSheet by remember { mutableStateOf(false) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val cameraPermissionLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}

    val cameraLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success && imageUri != null) {
                bitmap = loadBitmap(context, imageUri!!)
                onImageSelected(imageUri)
            }
        }

    val galleryLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                bitmap = loadBitmap(context, it)
                onImageSelected(it)
            }
        }

    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(Color.White),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF2E7D32), RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .padding(14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(title, color = Color.White, style = MaterialTheme.typography.titleMedium)
            }

            Column(Modifier.padding(16.dp)) {
                val clickModifier = Modifier.fillMaxWidth().height(200.dp)
                    .clickable { showSheet = true }
                    .background(Color.White, RoundedCornerShape(12.dp))
                    .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))

                Box(modifier = clickModifier, contentAlignment = Alignment.Center) {
                    if (bitmap != null) Image(bitmap = bitmap!!.asImageBitmap(), contentDescription = null, modifier = Modifier.fillMaxSize())
                    else Icon(Icons.Default.Add, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(40.dp))
                }

                Spacer(Modifier.height(12.dp))
                Text(
                    text = if (bitmap == null) "Upload File" else "Re-Upload File",
                    modifier = Modifier.align(Alignment.CenterHorizontally).clickable { showSheet = true },
                    color = Color(0xFF1565C0)
                )
            }
        }
    }

    if (showSheet) {
        ModalBottomSheet(onDismissRequest = { showSheet = false }, containerColor = Color.White) {
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                Text("Choose document file", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(20.dp))

                BottomSheetRow("Camera", Icons.Default.CameraAlt) {
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                        imageUri = createImageUri(context)
                        cameraLauncher.launch(imageUri!!)
                    } else cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    showSheet = false
                }

                Spacer(Modifier.height(12.dp))
                BottomSheetRow("Gallery", Icons.Default.Photo) {
                    galleryLauncher.launch("image/*")
                    showSheet = false
                }

                Spacer(Modifier.height(30.dp))
            }
        }
    }
}

@Composable
private fun BottomSheetRow(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable { onClick() }.padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null)
        Spacer(Modifier.width(12.dp))
        Text(text)
    }
}

private fun createImageUri(context: Context): Uri =
    context.contentResolver.insert(
        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
        ContentValues().apply { put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg") }
    )!!

private fun loadBitmap(context: Context, uri: Uri): android.graphics.Bitmap? =
    try {
        context.contentResolver.openInputStream(uri).use { BitmapFactory.decodeStream(it) }
    } catch (e: Exception) { e.printStackTrace(); null }