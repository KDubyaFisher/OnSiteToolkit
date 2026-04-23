package com.koltfisher.onsitetoolkit.data

import com.koltfisher.onsitetoolkit.model.ChecklistCategory

val troubleshootingChecklists = listOf(
    ChecklistCategory(
        title = "No Internet",
        steps = listOf(
            "Verify physical connection or Wi-Fi connection",
            "Check IP address configuration",
            "Ping default gateway",
            "Ping external IP address",
            "Test DNS resolution",
            "Restart adapter or device if needed"
        )
    ),
    ChecklistCategory(
        title = "Printer Offline",
        steps = listOf(
            "Confirm printer has power",
            "Verify network or USB connection",
            "Check printer IP address",
            "Ping the printer",
            "Clear print queue",
            "Print test page"
        )
    ),
    ChecklistCategory(
        title = "Switch Port Down",
        steps = listOf(
            "Check cable connection",
            "Verify link lights",
            "Confirm port is enabled",
            "Check VLAN assignment",
            "Review port security settings",
            "Test with known-good cable/device"
        )
    ),
    ChecklistCategory(
        title = "AP Not Broadcasting",
        steps = listOf(
            "Confirm AP has power / PoE",
            "Check switch port status",
            "Verify SSID is enabled",
            "Check controller/cloud status",
            "Reboot AP if appropriate",
            "Test from another device"
        )
    ),
    ChecklistCategory(
        title = "Scanner Not Working",
        steps = listOf(
            "Verify scanner power and connection",
            "Test local scan",
            "Check browser extension/software",
            "Confirm scanner is selected in app/site",
            "Restart browser or PC",
            "Update scanner software if needed"
        )
    )
)