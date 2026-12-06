package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Accessible
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalParking
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Train
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.data.TempleDataRepository
import com.example.model.AppLanguage
import com.example.model.LocalizedText
import com.example.ui.components.SacredCard
import com.example.ui.components.SacredSubScreenHeader
import com.example.ui.theme.AlertCrimson
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SacredSaffron
import com.example.ui.theme.SoftParchment
import com.example.ui.theme.TempleGold
import com.example.ui.theme.WarmIvory
import com.example.util.ExternalIntents

@Composable
fun DevoteeGuideScreen(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                SacredSubScreenHeader(
                    title = AppStrings.quickGuide.get(language),
                    subtitle = "PIN ${TempleDataRepository.PIN_CODE} • Maharashtra",
                    language = language,
                    onSelectLanguage = onSelectLanguage,
                    onBack = onBack
                )
            }

            // Address & Official Contact
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    borderColor = TempleGold.copy(alpha = 0.4f)
                ) {
                    GuideCardTitle(
                        icon = Icons.Default.LocationOn,
                        title = LocalizedText(
                            "Temple Address & Official Portal",
                            "मंदिर पत्ता व अधिकृत संकेतस्थळ",
                            "मंदिर पता एवं आधिकारिक पोर्टल"
                        ).get(language)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = LocalizedText(
                            "Shri Shaneshwar Devasthan Trust, Shani Shingnapur, Taluka Newasa, District Ahilyanagar (Ahmednagar), Maharashtra – 414105, India.",
                            "श्री शनैश्वर देवस्थान ट्रस्ट, शनी शिंगणापूर, तालुका नेवासा, जिल्हा अहिल्यानगर (अहमदनगर), महाराष्ट्र – ४१४१०५.",
                            "श्री शनैश्वर देवस्थान ट्रस्ट, शनि शिंगणापुर, तालुका नेवासा, जिला अहिल्यानगर (अहमदनगर), महाराष्ट्र – 414105।"
                        ).get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmIvory
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                ExternalIntents.openGoogleMapsPin(
                                    context,
                                    TempleDataRepository.TEMPLE_LAT,
                                    TempleDataRepository.TEMPLE_LON,
                                    "Shri Shani Shingnapur Temple"
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("guide_maps_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TempleGold,
                                contentColor = ObsidianVoid
                            )
                        ) {
                            Text(AppStrings.openInGoogleMaps.get(language))
                        }
                        OutlinedButton(
                            onClick = {
                                ExternalIntents.openWebsite(
                                    context,
                                    TempleDataRepository.OFFICIAL_DEVASTHAN_URL
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("guide_website_btn"),
                            border = BorderStroke(1.dp, TempleGold.copy(alpha = 0.5f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.OpenInNew,
                                contentDescription = null,
                                tint = BrightGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Official Site", color = BrightGold)
                        }
                    }
                }
            }

            // How to Reach (Railways & Bus)
            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    GuideCardTitle(
                        icon = Icons.Default.Train,
                        title = LocalizedText(
                            "Nearest Railway Stations",
                            "जवळची रेल्वे स्थानके",
                            "निकटतम रेलवे स्टेशन"
                        ).get(language)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GuideBullet("Rahuri Railway Station (~32 km)")
                    GuideBullet("Ahilyanagar / Ahmednagar Junction (~35 km — Major rail hub)")
                    GuideBullet("Belapur / Shrirampur Station (~45 km)")
                    GuideBullet("Sainagar Shirdi Station (~73 km) & Kopargaon (~78 km)")
                }
            }

            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    GuideCardTitle(
                        icon = Icons.Default.DirectionsBus,
                        title = LocalizedText(
                            "Bus & Road Connectivity",
                            "बस व रस्ते वाहतूक",
                            "बस एवं सड़क मार्ग"
                        ).get(language)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GuideBullet("Shani Shingnapur MSRTC Bus Stand (300 m from Temple)")
                    GuideBullet("Direct state buses from Pune (~160 km), Shirdi (~72 km), Ahilyanagar (~35 km), and Chhatrapati Sambhajinagar (~84 km)")
                    GuideBullet("Nearest Airports: Shirdi International Airport (~75 km) & Chhatrapati Sambhajinagar Airport (~88 km)")
                }
            }

            // Parking Information
            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    GuideCardTitle(
                        icon = Icons.Default.LocalParking,
                        title = LocalizedText(
                            "Parking Information",
                            "वाहन पार्किंग माहिती",
                            "पार्किंग जानकारी"
                        ).get(language)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GuideBullet("Devasthan Main Vehicle Parking (~390 m South of temple) handles cars, bikes, and buses.")
                    GuideBullet("On Saturdays and Shani Amavasya, overflow parking opens along the East Bypass & Sonai road.")
                    GuideBullet("Prefer official trust parking slips and avoid parking in narrow village approach lanes.")
                }
            }

            // Temple Rules & Dress Guidelines
            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    GuideCardTitle(
                        icon = Icons.Default.Checkroom,
                        title = LocalizedText(
                            "Temple Rules & Dress Guidelines",
                            "मंदिर नियम व वेशभूषा मार्गदर्शक",
                            "मंदिर नियम एवं वेशभूषा निर्देश"
                        ).get(language)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GuideBullet("Wear modest, traditional, respectful attire suitable for a sacred shrine.")
                    GuideBullet("Deposit footwear securely at designated Devasthan stands before entering the courtyard.")
                    GuideBullet("Use official oil offering counters and follow queue marshals near the Chautara.")
                    GuideBullet("Photography or videography directly at the sanctum platform is restricted—follow posted signs.")
                }
            }

            // Senior Citizen & Accessibility Facilities
            item {
                SacredCard(modifier = Modifier.padding(horizontal = 16.dp)) {
                    GuideCardTitle(
                        icon = Icons.Default.Accessible,
                        title = LocalizedText(
                            "Senior Citizens & Divyangjan Facilities",
                            "ज्येष्ठ नागरिक व दिव्यांग सुविधा",
                            "वरिष्ठ नागरिक एवं दिव्यांग सुविधाएं"
                        ).get(language)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GuideBullet("Wheelchair assistance is available near the main Devasthan enquiry counter.")
                    GuideBullet("Dedicated shaded waiting zones, seating benches, and free RO drinking water counters.")
                    GuideBullet("Senior citizens are advised to visit on weekdays (Tue–Thu) between 5:00 AM and 8:30 AM.")
                }
            }

            // Medical & Emergency Contacts (Real Dialer Intents)
            item {
                SacredCard(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    borderColor = AlertCrimson.copy(alpha = 0.55f)
                ) {
                    GuideCardTitle(
                        icon = Icons.Default.LocalHospital,
                        title = LocalizedText(
                            "Medical & Emergency Contacts",
                            "वैद्यकीय व आपत्कालीन संपर्क",
                            "चिकित्सा एवं आपातकालीन संपर्क"
                        ).get(language)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = LocalizedText(
                            "Primary Health Centre is ~460 m from the temple. Use verified national emergency numbers below for immediate assistance:",
                            "प्राथमिक आरोग्य केंद्र मंदिरापासून ४६० मीटरवर आहे. तत्काळ मदतीसाठी खालील आपत्कालीन क्रमांक वापरा:",
                            "प्राथमिक स्वास्थ्य केंद्र मंदिर से 460 मीटर दूर है। त्वरित सहायता हेतु नीचे दिए आपातकालीन नंबर उपयोग करें:"
                        ).get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftParchment
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        EmergencyDialButton("112", "Emergency", Modifier.weight(1f)) {
                            ExternalIntents.dialPhoneNumber(context, "112")
                        }
                        EmergencyDialButton("108", "Ambulance", Modifier.weight(1f)) {
                            ExternalIntents.dialPhoneNumber(context, "108")
                        }
                        EmergencyDialButton("100", "Police", Modifier.weight(1f)) {
                            ExternalIntents.dialPhoneNumber(context, "100")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GuideCardTitle(icon: ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BrightGold,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = WarmIvory
        )
    }
}

@Composable
private fun GuideBullet(text: String) {
    Row(
        modifier = Modifier.padding(vertical = 3.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = SacredSaffron
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = SoftParchment
        )
    }
}

@Composable
private fun EmergencyDialButton(
    number: String,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.testTag("dial_$number"),
        colors = ButtonDefaults.buttonColors(
            containerColor = AlertCrimson,
            contentColor = WarmIvory
        ),
        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 10.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = "Call $label",
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(number, style = MaterialTheme.typography.titleSmall)
            }
            Text(label, style = MaterialTheme.typography.labelSmall)
        }
    }
}
