package com.gm.doneapp.ui.screens


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gm.doneapp.data.room_db.SingleTask


@OptIn(ExperimentalMaterial3Api::class)
//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SingleTaskEditor(
    task: SingleTask?,
    onSave: (String) -> Unit,
    onCancel: () -> Unit
){

    // stato per quello che stiamo scrivendo
    var taskTitle by remember { mutableStateOf(task?.taskTitle ?: "") }

    ModalBottomSheet(
        onDismissRequest = onCancel,
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp).navigationBarsPadding()
        ) {
            Text(
                text = if(task==null) "Create New Task" else "Edit Task", // dopo aggiungere controllo edit/create
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value= taskTitle,
                onValueChange = {
                    taskTitle = it
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {Text(text= "Add a task...")},
                shape = RoundedCornerShape(15.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {onSave(taskTitle.trim())},
                enabled = taskTitle.isNotBlank(),
                modifier = Modifier.fillMaxWidth().height(70.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(contentColor = Color.White, containerColor = Color.Black)
            ) {
                Text(text = "Save Task!", fontSize = 20.sp)
                
            }
        }
    }
}