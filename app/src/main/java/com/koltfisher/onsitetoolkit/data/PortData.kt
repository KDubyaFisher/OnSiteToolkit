package com.koltfisher.onsitetoolkit.data

import com.koltfisher.onsitetoolkit.model.PortInfo

val commonPorts = listOf(
    PortInfo("20/21", "FTP", "File Transfer Protocol"),
    PortInfo("22", "SSH", "Secure Shell remote access"),
    PortInfo("23", "Telnet", "Unencrypted remote access"),
    PortInfo("25", "SMTP", "Mail transfer"),
    PortInfo("53", "DNS", "Domain name resolution"),
    PortInfo("67/68", "DHCP", "Dynamic host configuration"),
    PortInfo("80", "HTTP", "Web traffic"),
    PortInfo("110", "POP3", "Post Office Protocol v3"),
    PortInfo("123", "NTP", "Network Time Protocol"),
    PortInfo("143", "IMAP", "Internet Message Access Protocol"),
    PortInfo("161", "SNMP", "Network monitoring and management"),
    PortInfo("389", "LDAP", "Directory services"),
    PortInfo("443", "HTTPS", "Secure web traffic"),
    PortInfo("3389", "RDP", "Remote Desktop Protocol"),
    PortInfo("8080", "HTTP-Alt", "Alternate web port")
)