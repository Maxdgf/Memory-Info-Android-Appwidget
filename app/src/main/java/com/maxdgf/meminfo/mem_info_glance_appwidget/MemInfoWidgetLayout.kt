package com.maxdgf.meminfo.mem_info_glance_appwidget

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.ColorFilter
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.appwidget.LinearProgressIndicator
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.height
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.unit.ColorProvider
import com.maxdgf.meminfo.R

/** Creates row with icon, progressbar and captions for displaying memory data.
 *
 * @param totalMemoryGb total memory size in GB
 * @param usedMemoryGb used memory size in GB
 * @param iconResId icon's drawable resource id
 * @param caption data caption
 * @param progressColor progressbar's track color provider
 * @param progressBackgroundColor progressbar's background color provider */
@Composable
private fun MemoryDataProgressbar(
    totalMemoryGb: Float,
    usedMemoryGb: Float,
    @DrawableRes iconResId: Int,
    caption: String,
    progressColor: ColorProvider,
    progressBackgroundColor: ColorProvider
) {
    Row(
        modifier = GlanceModifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Decorative icon
        Image(
            provider = ImageProvider(iconResId),
            contentDescription = "$caption memory data icon",
            modifier = GlanceModifier
                .size(25.dp)
                .semantics { testTag = "${caption}_icon" },
            colorFilter = ColorFilter.tint(GlanceTheme.colors.onSurface)
        )

        Spacer(modifier = GlanceModifier.width(10.dp))

        Box(
            modifier = GlanceModifier.defaultWeight(),
            contentAlignment = Alignment.Center
        ) {
            // Used memory progressbar
            LinearProgressIndicator(
                progress = (usedMemoryGb * 1.0f) / totalMemoryGb,
                modifier = GlanceModifier
                    .fillMaxWidth()
                    .semantics { testTag = "${caption}_progressbar" },
                color = progressColor,
                backgroundColor = progressBackgroundColor
            )

            Row(
                modifier = GlanceModifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp)
            ) {
                // Total memory text
                Text(
                    text = "$caption ${"%.1f".format((usedMemoryGb * 100) / totalMemoryGb)}%",
                    modifier = GlanceModifier.semantics { testTag = "${caption}_total_GB" },
                    maxLines = 1,
                    style = TextStyle(
                        fontSize = 11.sp,
                        color = GlanceTheme.colors.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                )

                Spacer(modifier = GlanceModifier.defaultWeight())

                // Used memory text
                Text(
                    text = "${"%.1f".format(usedMemoryGb)}/${"%.1f".format(totalMemoryGb)} GB",
                    modifier = GlanceModifier.semantics { testTag = "${caption}_used_GB" },
                    maxLines = 1,
                    style = TextStyle(
                        fontSize = 11.sp,
                        color = GlanceTheme.colors.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

/** Creates memory info widget's UI layout.
 *
 * @param androidVersion Android's version string
 * @param sdkVersion Android SDK version int
 * @param deviceModelName device's model name
 * @param deviceManufacturer device's manufacturer name
 * @param totalStorageGb device's total storage memory size in GB
 * @param usedStorageGb device's used storage memory size in GB
 * @param totalRamGb device's total RAM size in GB
 * @param usedRamGb device's used RAM size in GB */
@Composable
fun MemInfoWidgetLayout(
    androidVersion: String,
    sdkVersion: Int,
    deviceModelName: String,
    deviceManufacturer: String,
    totalStorageGb: Float,
    usedStorageGb: Float,
    totalRamGb: Float,
    usedRamGb: Float,
    lowMemoryMode: Boolean
) {
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(colorProvider = GlanceTheme.colors.surface)
            .padding(10.dp)
    ) {
        // Device's data row
        Row(
            modifier = GlanceModifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                provider = ImageProvider(R.drawable.baseline_phone_android_24),
                contentDescription = "Phone data icon",
                modifier = GlanceModifier.size(25.dp),
                colorFilter = ColorFilter.tint(GlanceTheme.colors.onSurface)
            )

            Spacer(modifier = GlanceModifier.width(10.dp))

            Box(
                modifier = GlanceModifier
                    .fillMaxWidth()
                    .background(GlanceTheme.colors.onSurface)
                    .cornerRadius(6.dp)
                    .padding(2.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Android $androidVersion, SDK $sdkVersion, $deviceModelName ($deviceManufacturer)",
                    modifier = GlanceModifier.semantics { testTag = "device_data" },
                    maxLines = 1,
                    style = TextStyle(
                        fontSize = 12.sp,
                        color = GlanceTheme.colors.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }

        Spacer(modifier = GlanceModifier.height(7.dp))

        // Device's storage memory data progressbar
        MemoryDataProgressbar(
            totalMemoryGb = totalStorageGb,
            usedMemoryGb = usedStorageGb,
            iconResId = R.drawable.outline_storage_24,
            caption = "Storage",
            progressColor = GlanceTheme.colors.tertiary,
            progressBackgroundColor = GlanceTheme.colors.tertiaryContainer
        )

        Spacer(modifier = GlanceModifier.height(7.dp))

        // Device's RAM data progressbar
        MemoryDataProgressbar(
            totalMemoryGb = totalRamGb,
            usedMemoryGb = usedRamGb,
            iconResId = R.drawable.outline_memory_alt_24,
            caption = "RAM${if (lowMemoryMode) "(low memory mode)" else ""}",
            progressColor = GlanceTheme.colors.secondary,
            progressBackgroundColor = GlanceTheme.colors.secondaryContainer
        )
    }
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(
    widthDp = 350,
    heightDp = 100
)
@Composable
private fun MemInfoWidgetLayoutPreview() {
    MemInfoWidgetLayout(
        androidVersion = "14",
        sdkVersion = 34,
        deviceModelName = "Some model",
        deviceManufacturer = "manufacturer",
        totalStorageGb = 256.0f,
        usedStorageGb = 110.5f,
        totalRamGb = 8.0f,
        usedRamGb = 5.3f,
        lowMemoryMode = false
    )
}