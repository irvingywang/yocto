# set up a static IP address
do_install:append:raspberrypi-cm5-io-board() {
    sed -i '/^iface eth0 inet dhcp$/c\
iface eth0 inet static\
    address 192.168.50.2\
    netmask 255.255.255.0' "${D}${sysconfdir}/network/interfaces"
}
