FILESEXTRAPATHS:prepend := "${THISDIR}:"
SRC_URI:append:raspberrypi-cm5-io-board = " file://interfaces.cfg"

do_install:append:raspberrypi-cm5-io-board() {
    install -m 0644 "${UNPACKDIR}/interfaces.cfg" "${D}${sysconfdir}/network/interfaces"
}
