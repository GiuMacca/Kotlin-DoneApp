package com.gm.doneapp.ui.screens

import android.provider.CalendarContract
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gm.doneapp.data.room_db.SingleTask


//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SingleTask(
    task: SingleTask,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onIsChanged:(Boolean) -> Unit
){

    Card(
        modifier = Modifier.fillMaxWidth().padding(5.dp),
        colors = CardDefaults.cardColors(
            if(task.isDone) Color.DarkGray
                    else Color.White
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { onIsChanged(!task.isDone) },
                modifier = Modifier.size(20.dp)
            ) {
                Icon(
                    imageVector = if(task.isDone) Icons.Default.RadioButtonChecked
                            else Icons.Default.RadioButtonUnchecked,
                    contentDescription = ""
                )
            }
            Spacer(modifier = Modifier.padding(horizontal = 5.dp))
            Text(
                text = task.taskTitle,
                textDecoration = if(task.isDone) TextDecoration.LineThrough else TextDecoration.None,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold

            )

            Spacer(modifier = Modifier.padding(horizontal = 50.dp))

            Row{

                IconButton(
                    onClick =  onEditClick
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "",
                    )
                }


                IconButton(
                    onClick = onDeleteClick
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "",
                        tint = Color.Red,
                    )
                }

            }
        }
    }
}