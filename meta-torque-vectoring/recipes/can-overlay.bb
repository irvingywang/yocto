SUMMARY = "CAN device-tree"
inherit devicetree

COMPATIBLE_MACHINE = "^raspberrypi-cm5-io-board$"

FILESEXTRAPATHS:prepend := "${THISDIR}:"
SRC_URI = "file://can.dts"
DT_FILES = "can.dts"
