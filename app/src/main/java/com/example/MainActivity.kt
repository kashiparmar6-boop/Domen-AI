package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlin.math.cos
import kotlin.math.sin

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          AIEcosystemInfographic(modifier = Modifier.padding(innerPadding))
        }
      }
    }
  }
}

@Composable
fun AIEcosystemInfographic(modifier: Modifier = Modifier) {
  Box(modifier = modifier.fillMaxSize().background(DeepSpace)) {
    HolographicGridBackground()
    
    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(bottom = 64.dp),
      verticalArrangement = Arrangement.spacedBy(40.dp)
    ) {
      item { HeaderSection() }
      item { MultiLayerArchitectureSection() }
      item { CoreFoundationSection() }
      item { DataInfrastructureSection() }
      item { ModelDevelopmentSection() }
      item { MLOpsSection() }
      item { AIPlatformSection() }
      item { ApplicationSection() }
      item { ResponsibleAISection() }
      item { GovernanceSection() }
      item { SecuritySection() }
      item { ContinuousImprovementSection() }
      item { HardwareInfrastructureSection() }
      item { UserInteractionSection() }
      item { FinalSummarySection() }
    }
  }
}

@Composable
fun HolographicGridBackground() {
  Canvas(modifier = Modifier.fillMaxSize()) {
    val gridSize = 50.dp.toPx()
    val lineColor = NeonCyan.copy(alpha = 0.04f)
    
    var x = 0f
    while (x < size.width) {
      drawLine(lineColor, Offset(x, 0f), Offset(x, size.height), 1f)
      x += gridSize
    }
    var y = 0f
    while (y < size.height) {
      drawLine(lineColor, Offset(0f, y), Offset(size.width, y), 1f)
      y += gridSize
    }
  }
}

@Composable
fun SectionTitle(title: String, color: Color) {
  Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 24.dp)) {
    Box(modifier = Modifier.width(4.dp).height(24.dp).background(color, RoundedCornerShape(2.dp)))
    Spacer(modifier = Modifier.width(12.dp))
    Text(title, color = color, fontSize = 18.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
  }
}

@Composable
fun HeaderSection() {
  Box(modifier = Modifier.fillMaxWidth().height(450.dp)) {
    Image(
      painter = painterResource(id = R.drawable.ai_ecosystem_bg_1784851233752),
      contentDescription = "AI Background",
      contentScale = ContentScale.Crop,
      modifier = Modifier.fillMaxSize()
    )
    Box(
      modifier = Modifier.fillMaxSize().background(
        Brush.verticalGradient(
          colors = listOf(DeepSpace.copy(alpha = 0.3f), DeepSpace),
          startY = 200f
        )
      )
    )
    Column(
      modifier = Modifier.fillMaxSize().padding(24.dp),
      verticalArrangement = Arrangement.Bottom,
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Box(modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(ElectricBlue.copy(alpha = 0.15f)).border(1.dp, ElectricBlue, RoundedCornerShape(8.dp)).padding(horizontal = 12.dp, vertical = 6.dp)) {
        Text("ENTERPRISE AI ARCHITECTURE", color = ElectricBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
      }
      Spacer(modifier = Modifier.height(16.dp))
      Text(
        "ARTIFICIAL INTELLIGENCE ECOSYSTEM",
        color = SoftWhite,
        fontSize = 28.sp,
        fontWeight = FontWeight.Black,
        textAlign = TextAlign.Center,
        letterSpacing = 2.sp,
        lineHeight = 34.sp
      )
      Spacer(modifier = Modifier.height(12.dp))
      Text(
        "A complete roadmap from AI research and infrastructure to intelligent applications and responsible AI governance.",
        color = NeonCyan,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        lineHeight = 20.sp
      )
    }
  }
}

@Composable
fun MultiLayerArchitectureSection() {
  Column {
    SectionTitle("MULTI-LAYER ARCHITECTURE", NeonCyan)
    Spacer(modifier = Modifier.height(24.dp))
    
    Box(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().height(300.dp).clip(RoundedCornerShape(20.dp)).background(CyberSurface).border(1.dp, NeonCyan.copy(alpha=0.3f), RoundedCornerShape(20.dp)), contentAlignment = Alignment.Center) {
      Canvas(modifier = Modifier.fillMaxSize()) {
        val center = Offset(size.width / 2, size.height / 2)
        val maxRadius = size.minDimension / 2 - 20.dp.toPx()
        
        val colors = listOf(NeonPurple, ElectricBlue, NeonCyan, EmeraldGreen, AmberWarning)
        val texts = listOf("Research", "Data", "Models", "Platforms", "Apps")
        
        for (i in 4 downTo 0) {
          val radius = maxRadius * ((i + 1) / 5f)
          drawCircle(
            color = colors[i].copy(alpha = 0.1f),
            radius = radius,
            center = center
          )
          drawCircle(
            color = colors[i],
            radius = radius,
            center = center,
            style = Stroke(width = 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f))
          )
        }
      }
      
      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ArchLayerText("Apps & Industry", AmberWarning)
        ArchLayerText("Platforms & APIs", EmeraldGreen)
        ArchLayerText("ML & DL Models", NeonCyan)
        ArchLayerText("Data Engineering", ElectricBlue)
        ArchLayerText("Research & Compute", NeonPurple)
      }
    }
  }
}

@Composable
fun ArchLayerText(text: String, color: Color) {
  Box(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(CyberGlass.copy(alpha=0.8f)).border(1.dp, color, RoundedCornerShape(12.dp)).padding(horizontal = 16.dp, vertical = 8.dp)) {
    Text(text, color = SoftWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
  }
}

@Composable
fun CoreFoundationSection() {
  Column {
    SectionTitle("CORE FOUNDATION", NeonPurple)
    Spacer(modifier = Modifier.height(20.dp))
    
    Row(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      FoundationCard("Mathematics", listOf("Linear Algebra", "Probability & Stats", "Calculus", "Optimization"), Icons.Rounded.Calculate, Modifier.weight(1f))
      FoundationCard("Computer Science", listOf("Algorithms", "Data Structures", "Distributed Systems", "Programming"), Icons.Rounded.Code, Modifier.weight(1f))
    }
    Spacer(modifier = Modifier.height(16.dp))
    Row(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth()) {
      FoundationCard("AI Research", listOf("Neural Networks", "Cognitive Science", "Reinforcement Learning", "Computer Vision", "NLP"), Icons.Rounded.Psychology, Modifier.fillMaxWidth())
    }
  }
}

@Composable
fun FoundationCard(title: String, items: List<String>, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
  Column(modifier = modifier.clip(RoundedCornerShape(16.dp)).background(CyberGlass).border(1.dp, NeonPurple.copy(alpha=0.3f), RoundedCornerShape(16.dp)).padding(16.dp)) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(icon, contentDescription = null, tint = NeonPurple, modifier = Modifier.size(24.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(title, color = NeonPurple, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
    Spacer(modifier = Modifier.height(12.dp))
    items.forEach { item ->
      Row(modifier = Modifier.padding(bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(4.dp).clip(CircleShape).background(TextMuted))
        Spacer(modifier = Modifier.width(8.dp))
        Text(item, color = SoftWhite, fontSize = 12.sp)
      }
    }
  }
}

@Composable
fun DataInfrastructureSection() {
  Column {
    SectionTitle("DATA INFRASTRUCTURE", ElectricBlue)
    Spacer(modifier = Modifier.height(20.dp))
    
    Box(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CyberSurface).border(1.dp, ElectricBlue.copy(alpha=0.3f), RoundedCornerShape(16.dp)).padding(20.dp)) {
      Column {
        DataStage("1. Data Collection", "Structured Data, Images, Audio, Video, Sensors, IoT", Icons.Rounded.CloudDownload)
        Box(modifier = Modifier.padding(start = 11.dp).width(2.dp).height(20.dp).background(OutlineCyber))
        DataStage("2. Data Engineering", "ETL Pipelines, Cleaning, Validation, Warehouses, Lakes", Icons.Rounded.AccountTree)
        Box(modifier = Modifier.padding(start = 11.dp).width(2.dp).height(20.dp).background(OutlineCyber))
        DataStage("3. Storage Solutions", "SQL & NoSQL DBs, Cloud Storage, Distributed Storage", Icons.Rounded.Storage)
      }
    }
  }
}

@Composable
fun DataStage(title: String, desc: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
  Row(verticalAlignment = Alignment.Top) {
    Icon(icon, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(24.dp))
    Spacer(modifier = Modifier.width(16.dp))
    Column {
      Text(title, color = SoftWhite, fontSize = 14.sp, fontWeight = FontWeight.Bold)
      Spacer(modifier = Modifier.height(4.dp))
      Text(desc, color = TextMuted, fontSize = 12.sp, lineHeight = 18.sp)
    }
  }
}

@Composable
fun ModelDevelopmentSection() {
  Column {
    SectionTitle("MODEL DEVELOPMENT", NeonCyan)
    Spacer(modifier = Modifier.height(20.dp))
    
    Column(modifier = Modifier.padding(horizontal = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
      ModelCategoryCard("Machine Learning", "Supervised, Unsupervised & Reinforcement Learning", Icons.Rounded.Memory)
      ModelCategoryCard("Deep Learning", "CNN, RNN, Transformers, Diffusion Models", Icons.Rounded.Layers)
      ModelCategoryCard("Foundation Models", "LLMs, Vision, Speech & Multimodal Models", Icons.Rounded.Hub)
    }
    
    Spacer(modifier = Modifier.height(24.dp))
    
    // Workflow Diagram
    Row(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(CyberGlass).border(1.dp, OutlineCyber, RoundedCornerShape(12.dp)).padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
      WorkflowStep("Raw Data")
      WorkflowArrow()
      WorkflowStep("Training")
      WorkflowArrow()
      WorkflowStep("Validation")
      WorkflowArrow()
      WorkflowStep("Deploy")
    }
  }
}

@Composable
fun ModelCategoryCard(title: String, desc: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
  Row(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(CyberGlass).border(1.dp, NeonCyan.copy(alpha=0.3f), RoundedCornerShape(12.dp)).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
    Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp)).background(NeonCyan.copy(alpha=0.1f)), contentAlignment = Alignment.Center) {
      Icon(icon, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(24.dp))
    }
    Spacer(modifier = Modifier.width(16.dp))
    Column {
      Text(title, color = SoftWhite, fontSize = 14.sp, fontWeight = FontWeight.Bold)
      Text(desc, color = TextMuted, fontSize = 12.sp)
    }
  }
}

@Composable
fun WorkflowStep(title: String) {
  Text(title, color = NeonCyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
}

@Composable
fun WorkflowArrow() {
  Icon(Icons.Rounded.ArrowForward, contentDescription = null, tint = OutlineCyber, modifier = Modifier.size(16.dp))
}

@Composable
fun MLOpsSection() {
  Column {
    SectionTitle("AI OPERATIONS (MLOps)", EmeraldGreen)
    Spacer(modifier = Modifier.height(20.dp))
    
    Box(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CyberSurface).border(1.dp, EmeraldGreen.copy(alpha=0.3f), RoundedCornerShape(16.dp)).padding(20.dp)) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Rounded.Sync, contentDescription = null, tint = EmeraldGreen, modifier = Modifier.size(48.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text("Automated Lifecycle Loop", color = SoftWhite, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        Text("Model Training • Version Control • CI/CD • Monitoring • Retraining • Experiment Tracking • Performance Analytics", color = TextMuted, fontSize = 12.sp, textAlign = TextAlign.Center, lineHeight = 18.sp)
      }
    }
  }
}

@Composable
fun AIPlatformSection() {
  Column {
    SectionTitle("AI PLATFORM", ElectricBlue)
    Spacer(modifier = Modifier.height(20.dp))
    
    Row(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
      PlatformCard("AI APIs", Icons.Rounded.Api, Modifier.weight(1f))
      PlatformCard("Cloud AI", Icons.Rounded.CloudQueue, Modifier.weight(1f))
      PlatformCard("Edge AI", Icons.Rounded.EdgesensorHigh, Modifier.weight(1f))
    }
    Spacer(modifier = Modifier.height(12.dp))
    Row(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
      PlatformCard("Model Serving", Icons.Rounded.Dns, Modifier.weight(1f))
      PlatformCard("Automation", Icons.Rounded.SmartToy, Modifier.weight(1f))
      PlatformCard("Workflows", Icons.Rounded.Schema, Modifier.weight(1f))
    }
  }
}

@Composable
fun PlatformCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
  Column(modifier = modifier.clip(RoundedCornerShape(8.dp)).background(CyberGlass).border(1.dp, ElectricBlue.copy(alpha=0.3f), RoundedCornerShape(8.dp)).padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
    Icon(icon, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(24.dp))
    Spacer(modifier = Modifier.height(8.dp))
    Text(title, color = SoftWhite, fontSize = 11.sp, textAlign = TextAlign.Center)
  }
}

@Composable
fun ApplicationSection() {
  Column {
    SectionTitle("APPLICATION LAYER", AmberWarning)
    Spacer(modifier = Modifier.height(20.dp))
    
    Column(modifier = Modifier.padding(horizontal = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        IndustryCard("Healthcare", "Medical Imaging, Diagnosis", Icons.Rounded.LocalHospital, Modifier.weight(1f))
        IndustryCard("Finance", "Fraud Detection, Risk", Icons.Rounded.AccountBalance, Modifier.weight(1f))
      }
      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        IndustryCard("Retail", "Recommendations, Analytics", Icons.Rounded.ShoppingCart, Modifier.weight(1f))
        IndustryCard("Manufacturing", "Predictive Maint, Robotics", Icons.Rounded.PrecisionManufacturing, Modifier.weight(1f))
      }
      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        IndustryCard("Transportation", "Autonomous, Routing", Icons.Rounded.DirectionsCar, Modifier.weight(1f))
        IndustryCard("Agriculture", "Smart Farming, Crops", Icons.Rounded.Agriculture, Modifier.weight(1f))
      }
    }
  }
}

@Composable
fun IndustryCard(title: String, desc: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
  Row(modifier = modifier.clip(RoundedCornerShape(8.dp)).background(CyberSurface).border(1.dp, AmberWarning.copy(alpha=0.3f), RoundedCornerShape(8.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
    Icon(icon, contentDescription = null, tint = AmberWarning, modifier = Modifier.size(20.dp))
    Spacer(modifier = Modifier.width(8.dp))
    Column {
      Text(title, color = SoftWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
      Text(desc, color = TextMuted, fontSize = 10.sp, lineHeight = 14.sp)
    }
  }
}

@Composable
fun ResponsibleAISection() {
  Column {
    SectionTitle("RESPONSIBLE AI", GoldMetallic)
    Spacer(modifier = Modifier.height(20.dp))
    
    Box(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CyberGlass).border(1.dp, GoldMetallic.copy(alpha=0.3f), RoundedCornerShape(16.dp)).padding(16.dp)) {
      Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Rounded.Balance, contentDescription = null, tint = GoldMetallic)
          Spacer(modifier = Modifier.width(8.dp))
          Text("Ethics & Fairness", color = SoftWhite, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text("Transparency • Explainability • Bias Detection • Fairness • Human Oversight • Privacy Protection • Safety • Accountability", color = TextMuted, fontSize = 12.sp, lineHeight = 18.sp)
      }
    }
  }
}

@Composable
fun GovernanceSection() {
  Column {
    SectionTitle("GOVERNANCE & COMPLIANCE", NeonCyan)
    Spacer(modifier = Modifier.height(20.dp))
    
    Box(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CyberSurface).border(1.dp, NeonCyan.copy(alpha=0.3f), RoundedCornerShape(16.dp)).padding(16.dp)) {
      Text("Risk Management • Regulatory Compliance • Audit Logging • Data Governance • Identity & Access Management • AI Policies", color = SoftWhite, fontSize = 12.sp, lineHeight = 18.sp, textAlign = TextAlign.Center)
    }
  }
}

@Composable
fun SecuritySection() {
  Column {
    SectionTitle("SECURITY LAYER", CyberRed)
    Spacer(modifier = Modifier.height(20.dp))
    
    Row(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
      SecurityBadge("Encryption")
      SecurityBadge("Secure APIs")
      SecurityBadge("Threat Detection")
      SecurityBadge("Adversarial Defense")
    }
  }
}

@Composable
fun RowScope.SecurityBadge(text: String) {
  Box(modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(CyberRed.copy(alpha=0.1f)).border(1.dp, CyberRed.copy(alpha=0.3f), RoundedCornerShape(8.dp)).padding(8.dp), contentAlignment = Alignment.Center) {
    Text(text, color = CyberRed, fontSize = 10.sp, textAlign = TextAlign.Center)
  }
}

@Composable
fun ContinuousImprovementSection() {
  Column {
    SectionTitle("CONTINUOUS IMPROVEMENT", EmeraldGreen)
    Spacer(modifier = Modifier.height(20.dp))
    
    Box(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CyberGlass).border(1.dp, EmeraldGreen.copy(alpha=0.3f), RoundedCornerShape(16.dp)).padding(16.dp)) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Rounded.Loop, contentDescription = null, tint = EmeraldGreen)
          Spacer(modifier = Modifier.width(8.dp))
          Text("Feedback Loop", color = SoftWhite, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text("User Feedback → Data Collection → Model Retraining → Evaluation → Deployment → Monitoring", color = TextMuted, fontSize = 12.sp, textAlign = TextAlign.Center, lineHeight = 18.sp)
      }
    }
  }
}

@Composable
fun HardwareInfrastructureSection() {
  Column {
    SectionTitle("HARDWARE INFRASTRUCTURE", NeonPurple)
    Spacer(modifier = Modifier.height(20.dp))
    
    Row(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
      HardwareItem(Icons.Rounded.Memory, "CPUs/GPUs/TPUs")
      HardwareItem(Icons.Rounded.Storage, "Cloud Clusters")
      HardwareItem(Icons.Rounded.Router, "Edge Devices")
      HardwareItem(Icons.Rounded.Speed, "High-Speed Net")
    }
  }
}

@Composable
fun HardwareItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
  Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(80.dp)) {
    Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(CyberSurface).border(1.dp, NeonPurple.copy(alpha=0.3f), CircleShape), contentAlignment = Alignment.Center) {
      Icon(icon, contentDescription = null, tint = NeonPurple)
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(text, color = SoftWhite, fontSize = 10.sp, textAlign = TextAlign.Center)
  }
}

@Composable
fun UserInteractionSection() {
  Column {
    SectionTitle("USER INTERACTION", ElectricBlue)
    Spacer(modifier = Modifier.height(20.dp))
    
    Box(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(CyberGlass).border(1.dp, OutlineCyber, RoundedCornerShape(16.dp)).padding(16.dp)) {
      Text("Chatbots • Voice Assistants • Image & Video Gen • Coding Assistants • Translation • Automation Agents", color = SoftWhite, fontSize = 12.sp, textAlign = TextAlign.Center, lineHeight = 18.sp)
    }
  }
}

@Composable
fun FinalSummarySection() {
  Column(modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Brush.verticalGradient(listOf(CyberSurface, DeepSpace))).border(1.dp, NeonCyan.copy(alpha=0.5f), RoundedCornerShape(24.dp)).padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
    Icon(Icons.Rounded.Hub, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(48.dp))
    Spacer(modifier = Modifier.height(16.dp))
    Text("THE COMPLETE AI ECOSYSTEM", color = SoftWhite, fontSize = 16.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, letterSpacing = 1.sp)
    Spacer(modifier = Modifier.height(16.dp))
    Text(
      "Artificial Intelligence is an interconnected ecosystem that combines research, data, computing infrastructure, machine learning, deployment platforms, governance, and human oversight. When these components work together responsibly, AI can power innovative solutions across science, business, healthcare, education, and many other industries.",
      color = TextMuted,
      fontSize = 13.sp,
      textAlign = TextAlign.Center,
      lineHeight = 20.sp
    )
  }
}
