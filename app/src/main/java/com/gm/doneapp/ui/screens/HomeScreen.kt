package com.gm.doneapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gm.doneapp.data.room_db.SingleTask
import com.gm.doneapp.viewmodel.TaskViewModel

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreen(viewModel: TaskViewModel){
    // stati
    val tasksList by viewModel.allTasks.collectAsState() // osservazione viewModel (stato) per aggiornamento UI

    // task che stiamo modificando o creando
    var taskEdit by remember { mutableStateOf<SingleTask?>(null) }

    // mostrare il dialog
    var showEditDialog by remember { mutableStateOf(false) }
    Scaffold(floatingActionButton = {
        // Add task
        ExtendedFloatingActionButton(
            onClick = { taskEdit = null
                      showEditDialog = true },
            shape = RoundedCornerShape(30.dp),
            elevation = FloatingActionButtonDefaults.elevation(5.dp),
            containerColor = Color.Black,
            contentColor = Color.White
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "",
                //tint = Color.White
            )
        }
    }) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 30.dp)
        ) {
            Text(
                text = "DoneAPP",
                modifier = Modifier.padding(top = 30.dp),
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,

            )
            Text(
                text = if(tasksList.isEmpty()) "" else "${tasksList.filter { !it.isDone }.size} left for DONE!"
            )

            if(tasksList.isEmpty()){
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ){
                    Text(text = "DONE!")
                }
            }else{
                // vecchia rv
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items( // mappo in singoli elementi
                        items = tasksList,
                        key ={ it.id }
                    ){ task ->
                        SingleTask(
                            task= task,
                            onEditClick = { taskEdit = task; showEditDialog = true},
                            onIsChanged = {check -> viewModel.updateTask(task.copy(isDone=check))},
                            onDeleteClick = { viewModel.deleteTask(task)},
                        )

                    }
                }
            }
        }
    }

    // bottomsheet
    if(showEditDialog){
        SingleTaskEditor(
            task = taskEdit,
            onSave = { newTaskTitle ->
                if(taskEdit == null){ // nuovo
                    viewModel.addTask(SingleTask(taskTitle =  newTaskTitle, isDone = false))
                }else{ // modifica
                    taskEdit?.let { currentTaskTitle ->
                        viewModel.updateTask(currentTaskTitle.copy(taskTitle = newTaskTitle))
                    }
                }
                showEditDialog = false
                taskEdit = null
            },
            onCancel = {
                showEditDialog = false
                taskEdit = null
            }
        )
    }

}

