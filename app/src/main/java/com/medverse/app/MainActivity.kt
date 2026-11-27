package com.medverse.app

import android.os.Bundle
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val Navy = Color(0xFF123B5D)
private val Teal = Color(0xFF087F8C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Navy,
                    secondary = Teal,
                    background = Color(0xFFF4F7FA),
                    surface = Color.White
                )
            ) { MedVerseApp() }
        }
    }
}

private data class Medicine(
    val name: String,
    val generic: String,
    val use: String,
    val caution: String
)

private val medicines = listOf(
    Medicine("Paracetamol", "Acetaminophen", "Commonly used for pain and fever.", "Check the strength and avoid taking multiple products containing paracetamol. Ask a clinician or pharmacist if you have liver disease or are unsure about the dose."),
    Medicine("Cetirizine", "Cetirizine", "An antihistamine used for allergy symptoms.", "May cause drowsiness. Check the label and ask a healthcare professional before combining it with alcohol or sedating medicines."),
    Medicine("Ibuprofen", "Ibuprofen", "An anti-inflammatory medicine used for pain and inflammation.", "May not be suitable for people with stomach ulcers, kidney disease, some heart conditions, or pregnancy. Ask a professional before use."),
    Medicine("Amoxicillin", "Amoxicillin", "A prescription antibiotic used for certain bacterial infections.", "Use only when prescribed. It does not treat viral infections. Tell your clinician about penicillin allergy."),
    Medicine("Azithromycin", "Azithromycin", "A prescription antibiotic used for certain bacterial infections.", "Use only when prescribed. It can interact with other medicines and may affect heart rhythm in some people."),
    Medicine("Cefixime", "Cefixime", "A prescription cephalosporin antibiotic for certain bacterial infections.", "Use only when prescribed. Tell your clinician about previous serious reactions to cephalosporin or penicillin antibiotics."),
    Medicine("Doxycycline", "Doxycycline", "A prescription antibiotic used for selected bacterial infections.", "Use only when prescribed. It may increase sun sensitivity and is not suitable in some stages of pregnancy or childhood."),
    Medicine("Metronidazole", "Metronidazole", "A prescription antimicrobial used for certain bacterial and parasitic infections.", "Use only when prescribed. Check alcohol advice and interactions with your pharmacist."),
    Medicine("Levocetirizine", "Levocetirizine", "An antihistamine used for allergy symptoms.", "May cause drowsiness. Ask a professional before use if you have kidney problems or take sedating medicines."),
    Medicine("Fexofenadine", "Fexofenadine", "An antihistamine used for allergy symptoms.", "Follow the product leaflet about fruit juice and antacid spacing. Ask a pharmacist if you have kidney disease."),
    Medicine("Loratadine", "Loratadine", "An antihistamine used for allergy symptoms.", "Usually less sedating than some antihistamines, but drowsiness can still occur. Check with a professional if you have liver disease."),
    Medicine("Omeprazole", "Omeprazole", "Reduces stomach acid and is used for some acid-related conditions.", "Long-term use should be reviewed by a clinician. Check interactions and seek advice for persistent symptoms."),
    Medicine("Pantoprazole", "Pantoprazole", "Reduces stomach acid and is used for some acid-related conditions.", "Use as directed. Long-term use and persistent symptoms should be reviewed by a healthcare professional."),
    Medicine("Ondansetron", "Ondansetron", "A prescription medicine used to prevent or treat nausea and vomiting.", "Can affect heart rhythm in some people and interact with other medicines. Use only as directed by a clinician."),
    Medicine("Metformin", "Metformin", "A prescription medicine commonly used to manage type 2 diabetes.", "Dose and suitability depend on kidney function and clinical factors. Follow your prescription; do not change treatment yourself."),
    Medicine("Glimepiride", "Glimepiride", "A prescription medicine used to help manage blood glucose in type 2 diabetes.", "Can cause low blood sugar. Take only as prescribed and discuss missed meals, symptoms, and other medicines with your clinician."),
    Medicine("Amlodipine", "Amlodipine", "A prescription calcium-channel blocker used for high blood pressure and some heart conditions.", "May cause ankle swelling or dizziness. Do not stop or change it without advice from your prescriber."),
    Medicine("Telmisartan", "Telmisartan", "A prescription medicine used for high blood pressure and selected cardiovascular conditions.", "Kidney function and potassium may need monitoring. Not suitable during pregnancy; consult your prescriber."),
    Medicine("Atorvastatin", "Atorvastatin", "A prescription statin used to lower cholesterol and reduce cardiovascular risk.", "Report unexplained muscle pain or weakness. Check for interactions and do not stop without prescriber advice."),
    Medicine("Salbutamol", "Salbutamol (Albuterol)", "A bronchodilator inhaler used for quick relief of breathing symptoms in some lung conditions.", "Follow your asthma or lung-care plan. Frequent need for relief medicine requires prompt clinical review."),
    Medicine("Montelukast", "Montelukast", "A prescription medicine used in some asthma and allergy treatment plans.", "It is not a rescue treatment for sudden breathing difficulty. Discuss possible mood or behaviour changes promptly with a clinician."),
    Medicine("ORS", "Oral Rehydration Salts", "A solution used to help replace water and electrolytes during dehydration.", "Mix exactly as directed on the sachet. Seek medical care for severe dehydration, blood in stool, or inability to drink."),
    Medicine("Vitamin D3", "Cholecalciferol", "A vitamin supplement used to prevent or treat vitamin D deficiency.", "Avoid taking high doses unless prescribed. Excess intake can be harmful; check other supplements for duplicate vitamin D."),
    Medicine("Calcium", "Calcium salts", "A supplement used when dietary calcium intake is inadequate or supplementation is advised.", "Can interact with some medicines and may not suit everyone. Ask a pharmacist about spacing and kidney-stone history."),
    Medicine("Ferrous Sulfate", "Ferrous sulfate", "An iron preparation used to prevent or treat iron deficiency when indicated.", "Keep away from children; overdose can be dangerous. Iron can interact with medicines and may cause stomach upset or dark stools."),
    Medicine("Aspirin", "Acetylsalicylic acid", "Used in selected pain or cardiovascular settings depending on the formulation and prescription.", "Can increase bleeding and irritate the stomach. Do not start low-dose aspirin for heart protection without medical advice."),
    Medicine("Diclofenac", "Diclofenac", "An anti-inflammatory medicine used for pain and inflammation.", "May increase stomach, kidney, and cardiovascular risks. Ask a professional before use, especially with ulcers, heart disease, kidney disease, or pregnancy."),
    Medicine("Clotrimazole", "Clotrimazole", "An antifungal medicine used for certain fungal skin or vaginal infections, depending on the product.", "Use the formulation for the intended body area and follow the leaflet. Seek advice if symptoms persist or worsen.")
)

@Composable
private fun MedVerseApp() {
    var page by remember { mutableStateOf("Home") }
    var query by remember { mutableStateOf("") }
    var selectedMedicine by remember { mutableStateOf<Medicine?>(null) }
    var firstDrug by remember { mutableStateOf("") }
    var secondDrug by remember { mutableStateOf("") }
    var interactionMessage by remember { mutableStateOf("") }
    var reminderText by remember { mutableStateOf("") }
    var reminders by remember { mutableStateOf(listOf<String>()) }
    var glossaryQuery by remember { mutableStateOf("") }
    var referenceMedicines by remember { mutableStateOf(listOf<Medicine>()) }
    var catalogueStatus by remember { mutableStateOf("Connecting to the RxNorm medicine reference catalogue…") }

    LaunchedEffect(Unit) {
        val result = withContext(Dispatchers.IO) {
            try {
                val connection = (URL("https://rxnav.nlm.nih.gov/REST/allconcepts.json?tty=IN%20PIN%20MIN").openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 15000
                    readTimeout = 30000
                }
                try {
                    if (connection.responseCode !in 200..299) error("Catalogue service error")
                    val body = connection.inputStream.bufferedReader().use { it.readText() }
                    val groups = JSONObject(body).optJSONObject("drugGroup")?.optJSONArray("conceptGroup")
                        ?: error("No medicine concepts were returned")
                    val found = linkedMapOf<String, Medicine>()
                    for (i in 0 until groups.length()) {
                        val properties = groups.optJSONObject(i)?.optJSONArray("conceptProperties") ?: continue
                        for (j in 0 until properties.length()) {
                            val name = properties.optJSONObject(j)?.optString("name")?.trim().orEmpty()
                            if (name.isNotBlank()) {
                                found.putIfAbsent(name.lowercase(), Medicine(name, name, "Medicine ingredient reference name from the U.S. National Library of Medicine RxNorm terminology.", "Reference catalogue entry only. This entry does not provide a dose, indication, suitability or treatment recommendation. Confirm local product information with a pharmacist or prescriber."))
                            }
                        }
                    }
                    found.values.toList()
                } finally { connection.disconnect() }
            } catch (e: Exception) { emptyList<Medicine>() }
        }
        referenceMedicines = result
        catalogueStatus = if (result.isNotEmpty()) result.size.toString() + " additional ingredient entries loaded from RxNorm. Internet connection is required to refresh this catalogue." else "Could not load the online medicine catalogue. Check your internet connection and try again."
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf("Home", "Medicines", "Interactions", "Reminders", "Learn").forEach { item ->
                    NavigationBarItem(
                        selected = page == item,
                        onClick = { page = item },
                        icon = { Text(when (item) { "Home" -> "⌂"; "Medicines" -> "＋"; "Interactions" -> "⇄"; "Reminders" -> "◷"; else -> "文" }) },
                        label = { Text(item) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("MedVerse", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, color = Navy)
            Text("Healthcare knowledge, wherever you are.", color = Teal)
            when (page) {
                "Home" -> {
                    Text("Your health companion", style = MaterialTheme.typography.headlineSmall)
                    Text("Explore medicine information, learn health terms and organise simple medication reminders.")
                    FeatureCard("Medicine information", "Search an expanded starter catalogue of common medicines.") { page = "Medicines" }
                    FeatureCard("Interaction safety", "Learn why medicine combinations should be checked by a professional.") { page = "Interactions" }
                    FeatureCard("Medication reminders", "Keep a simple reminder list on this screen.") { page = "Reminders" }
                    FeatureCard("Health language guide", "Understand common medical terms in English and Hindi.") { page = "Learn" }
                    Notice("Educational information only. MedVerse does not diagnose, prescribe, confirm medicine authenticity, or replace a doctor or pharmacist.")
                }
                "Medicines" -> {
                    Text("Medicine guide", style = MaterialTheme.typography.headlineSmall)
                    OutlinedTextField(query, { query = it; selectedMedicine = null }, Modifier.fillMaxWidth(), label = { Text("Search medicine name") }, singleLine = true)
                    val catalogue = (medicines + referenceMedicines).distinctBy { it.name.lowercase() }
                    Text(catalogueStatus, style = MaterialTheme.typography.bodySmall, color = Teal)
                    val matches = catalogue.filter { it.name.contains(query, true) || it.generic.contains(query, true) }
                    if (query.isBlank()) Text("Search by ingredient name. The online reference catalogue may contain thousands of entries.")
                    matches.forEach { medicine ->
                        OutlinedButton(onClick = { selectedMedicine = medicine }, modifier = Modifier.fillMaxWidth()) {
                            Text(medicine.name + "  ·  " + medicine.generic)
                        }
                    }
                    selectedMedicine?.let { medicine ->
                        Card {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(medicine.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text("Generic: ${medicine.generic}")
                                Text(medicine.use)
                                Text("Important caution", fontWeight = FontWeight.Bold, color = Teal)
                                Text(medicine.caution)
                            }
                        }
                    }
                    Notice("RxNorm is a U.S.-centric reference terminology and may not include many medicines marketed in India or other countries. Online results require internet access. This catalogue is not a complete local drug database or personal medical advice. Always verify the exact product and current leaflet with a qualified pharmacist or prescriber.")
                }
                "Interactions" -> {
                    Text("Medicine interaction safety", style = MaterialTheme.typography.headlineSmall)
                    Text("Enter two medicine names to prepare a question for your pharmacist or doctor.")
                    OutlinedTextField(firstDrug, { firstDrug = it }, Modifier.fillMaxWidth(), label = { Text("Medicine 1") }, singleLine = true)
                    OutlinedTextField(secondDrug, { secondDrug = it }, Modifier.fillMaxWidth(), label = { Text("Medicine 2") }, singleLine = true)
                    Button(onClick = { interactionMessage = "No verified interaction database is connected yet. Please ask a pharmacist or prescriber to review $firstDrug and $secondDrug." }, enabled = firstDrug.isNotBlank() && secondDrug.isNotBlank(), modifier = Modifier.fillMaxWidth()) { Text("Prepare safety note") }
                    if (interactionMessage.isNotBlank()) Text(interactionMessage, color = Teal)
                    Notice("A verified interaction database is not connected in this first version. MedVerse cannot determine whether this combination is safe. Do not start, stop or combine medicines based on this screen. Ask a pharmacist or prescriber.")
                }
                "Reminders" -> {
                    Text("My reminders", style = MaterialTheme.typography.headlineSmall)
                    Text("Add a note such as a medicine name and the time you intend to take it.")
                    OutlinedTextField(reminderText, { reminderText = it }, Modifier.fillMaxWidth(), label = { Text("Reminder note") }, placeholder = { Text("e.g. Vitamin tablet – 8:00 AM") })
                    Button(onClick = {
                        if (reminderText.isNotBlank()) {
                            reminders = reminders + reminderText.trim()
                            reminderText = ""
                        }
                    }, modifier = Modifier.fillMaxWidth()) { Text("Add reminder") }
                    if (reminders.isEmpty()) Text("No reminders added yet.")
                    reminders.forEachIndexed { index, item ->
                        Card {
                            Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(item, Modifier.weight(1f))
                                TextButton(onClick = { reminders = reminders.filterIndexed { i, _ -> i != index } }) { Text("Delete") }
                            }
                        }
                    }
                    Notice("These notes stay only in the current app session. Notifications and permanent encrypted storage are not implemented yet. Confirm your actual dose and schedule with your prescriber.")
                }
                else -> {
                    Text("Health language guide", style = MaterialTheme.typography.headlineSmall)
                    OutlinedTextField(glossaryQuery, { glossaryQuery = it }, Modifier.fillMaxWidth(), label = { Text("Find a medical term") }, singleLine = true)
                    val terms = listOf(
                        "Dose" to "मात्रा – the amount of a medicine taken at one time.",
                        "Side effect" to "दुष्प्रभाव – an unintended effect of a medicine.",
                        "Prescription" to "डॉक्टर की पर्ची – instructions from an authorised prescriber.",
                        "Generic name" to "जेनेरिक नाम – the standard name of an active medicine ingredient.",
                        "Expiry date" to "समाप्ति तिथि – the date after which a product should not be used."
                    )
                    terms.filter { glossaryQuery.isBlank() || it.first.contains(glossaryQuery, true) || it.second.contains(glossaryQuery, true) }
                        .forEach { (term, meaning) ->
                            Card { Column(Modifier.padding(14.dp)) { Text(term, fontWeight = FontWeight.Bold); Text(meaning) } }
                        }
                    Notice("Translations are simplified learning aids. For medical decisions, use the official product information in your country and ask a qualified professional.")
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("MedVerse MVP 0.1.0 · Built for learning and safer health conversations", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Navy)
            Text(description, color = Color.DarkGray)
        }
    }
}

@Composable
private fun Notice(message: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFEAF2F7)), modifier = Modifier.fillMaxWidth()) {
        Text(message, Modifier.padding(14.dp), style = MaterialTheme.typography.bodySmall)
    }
}
