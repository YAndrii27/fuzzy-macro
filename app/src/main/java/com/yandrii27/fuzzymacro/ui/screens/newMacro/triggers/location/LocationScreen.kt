package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.location

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.domain.model.LocationCondition
import com.yandrii27.fuzzymacro.ui.components.TopBarWithBackAndSaveButton

@Composable
fun LocationScreen(
    onBackClick: () -> Unit,
    onSaveClick: (latitude: Double, longitude: Double, radius: Int, condition: LocationCondition) -> Unit = { _, _, _, _ -> }
) {
    val context = LocalContext.current

    var latitude by remember { mutableDoubleStateOf(0.0000) }
    var longitude by remember { mutableDoubleStateOf(0.0000) }
    var radiusMeters by remember { mutableFloatStateOf(250f) }
    var condition by remember { mutableStateOf(LocationCondition.ENTER) }

    var isLocating by remember { mutableStateOf(false) }
    var statusMessage by remember { mutableStateOf<Int?>(null) }
    var showMapDialog by remember { mutableStateOf(false) }

    fun acquireLocation() {
        isLocating = true
        statusMessage = null

        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        if (locationManager == null) {
            statusMessage = R.string.location_service_unavailable
            isLocating = false
            return
        }

        val provider = when {
            locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
            locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
            else -> null
        }

        if (provider == null) {
            statusMessage = R.string.location_provider_disabled
            isLocating = false
            return
        }

        try {
            val lastLocation = locationManager.getLastKnownLocation(provider)
                ?: locationManager.getLastKnownLocation(LocationManager.PASSIVE_PROVIDER)

            if (lastLocation != null) {
                latitude = lastLocation.latitude
                longitude = lastLocation.longitude
                isLocating = false
            } else {
                locationManager.getCurrentLocation(
                    provider,
                    null,
                    context.mainExecutor
                ) { loc ->
                    isLocating = false
                    if (loc != null) {
                        latitude = loc.latitude
                        longitude = loc.longitude
                    } else {
                        statusMessage = R.string.unable_to_acquire_location
                    }
                }
            }
        } catch (e: SecurityException) {
            statusMessage = R.string.permission_not_granted
            isLocating = false
        } catch (e: Exception) {
            statusMessage = R.string.location_error
            isLocating = false
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val fineGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val coarseGranted = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

        if (fineGranted || coarseGranted) {
            acquireLocation()
        } else {
            statusMessage = R.string.location_permission_required
        }
    }

    fun requestLocationWithPermissions() {
        val hasFine = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val hasCoarse = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED

        if (hasFine || hasCoarse) {
            acquireLocation()
        } else {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    Scaffold(
        topBar = {
            TopBarWithBackAndSaveButton(
                title = R.string.choose_location,
                onBackClick = onBackClick,
                onSaveClick = {
                    onSaveClick(latitude, longitude, radiusMeters.toInt(), condition)
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LocationSummaryCard(
                latitude = latitude,
                longitude = longitude,
                radiusMeters = radiusMeters.toInt(),
                condition = condition
            )

            LocationMapCard(
                latitude = latitude,
                longitude = longitude,
                radiusMeters = radiusMeters.toInt(),
                onOpenMapClick = { showMapDialog = true }
            )

            CurrentLocationCard(
                isLocating = isLocating,
                statusMessage = statusMessage,
                onUseCurrentLocationClick = { requestLocationWithPermissions() }
            )

            GeofenceRadiusCard(
                radiusMeters = radiusMeters,
                onRadiusChange = { radiusMeters = it }
            )

            LocationConditionCard(
                selectedCondition = condition,
                onConditionSelect = { condition = it }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}