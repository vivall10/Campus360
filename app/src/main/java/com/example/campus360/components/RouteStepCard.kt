package com.example.campus360.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.campus360.model.RouteStep

@Composable
fun RouteStepCard(step: RouteStep, modifier: Modifier = Modifier) {
    Card(modifier  =   modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp)) {
        Column(modifier  =    Modifier.padding(12.dp)) {
            Image(painter   =   painterResource(id = step.imageRes), contentDescription = step.title,
                modifier   =    Modifier.fillMaxWidth().height(180.dp))
            Spacer(modifier   =   Modifier.height(8.dp))
            Text(text  =    step.title, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier   =   Modifier.height(4.dp))
            Text(text  =  step.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
