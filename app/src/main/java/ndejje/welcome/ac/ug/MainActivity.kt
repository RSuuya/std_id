package ndejje.welcome.ac.ug

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ndejje.welcome.ac.ug.ui.theme.StudentCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        StudentCard()
                    }
                }
            }
        }
    }
}

@Composable
fun StudentCard() {
    val nduMaroon = Color(0xFF731C24)
// The Outer Shell
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .aspectRatio(1.58f),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor =
            MaterialTheme.colorScheme.surfaceVariant.copy(0.3f)
        )
    ) {
// Master Canvas
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
//Top Maroon Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.25f)
                    .background(nduMaroon)
            )
//Bottom Maroon Strip
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(12.dp)
                    .background(nduMaroon)
            )
//Faint Watermarks
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(bottom = 24.dp), // Lifts it slightly above the bottom strip
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ndejje_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(200.dp)
                        .offset(x = (-80).dp, y = 30.dp),
                    alpha = 0.10f//Increases on the opacity
                )
                Image(
                    painter = painterResource(id = R.drawable.ndejje_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(200.dp)
                        .offset(x = 80.dp, y = 30.dp),
                    alpha = 0.10f
                )
            }
//Top Left ndu Logo
            Image(
                painter = painterResource(id = R.drawable.ndejje_logo),
                contentDescription = "University Logo",
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 12.dp, top = 10.dp)
                    .size(78.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )
//Top Right Ug Flag
            Image(
                painter = painterResource(id = R.drawable.ug_flag),
                contentDescription = "Uganda Flag",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 12.dp, top = 12.dp)
                    .width(75.dp)
                    .height(45.dp)
            )
//Main Content Column, this prevents any overlapping
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 12.dp), // Keeps content off the bottom maroon strip
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
// Spacer pushes the photo down precisely onto the maroon/white line
                Spacer(modifier = Modifier.fillMaxHeight(0.12f))
// Student Photo
                Box(
                    modifier = Modifier.size(95.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.lubega_photo),
                        contentDescription = "Student Photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .border(2.dp, nduMaroon, CircleShape)
                            .padding(2.dp)
                            .border(3.dp, Color.White, CircleShape)
                            .padding(3.dp)
                            .clip(CircleShape)
                    )
                }
// Typography, this sits directly below the photo
                Text(
                    text = stringResource(id = R.string.student_name),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Row {
                    Text(
                        text = "Programme: ",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Black
                    )
                    Text(
                        text = stringResource(id = R.string.programme),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
                Row {
                    Text(
                        text = "Registration Number: ",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Black
                    )
                    Text(
                        text = stringResource(id = R.string.reg_number),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
// Footer Section
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                Row {
                    Row {
                        Text(
                            text = "Date of Issue: ",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Black
                        )
                        Text(
                            text = stringResource(id = R.string.issue_date),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                    Spacer(modifier = Modifier.width(32.dp))
                    Row {
                        Text(
                            text = "Expiry Date: ",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Black
                        )
                        Text(
                            text = stringResource(id = R.string.expiry_date),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
//Barcode Placeholder
                Image(
                    painter = painterResource(id = R.drawable.bar_code),
                    contentDescription = "Barcode Placeholder",
                    modifier = Modifier
                        .width(250.dp)
                        .height(28.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(4.dp)) //Small space so barcode doesn't touch the
            }
        }
    }
}

@Preview(showBackground = true, name = "University ID Card")
@Composable
fun StudentCardPreview() {
    StudentCardTheme {
        StudentCard()
    }
}
