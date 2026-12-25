FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI:append:raspberrypi-cm5-io-board = " file://preempt-rt.cfg"

