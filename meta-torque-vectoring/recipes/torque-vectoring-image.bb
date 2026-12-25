require recipes-core/images/core-image-minimal.bb

SUMMARY = "Raspberry Pi CM5 OS image for torque vectoring"

# install openssh server
IMAGE_FEATURES += "ssh-server-openssh"

# set up root with no password
IMAGE_FEATURES += " \
    allow-root-login \
    empty-root-password \
    allow-empty-password \
"

# SocketCAN with MCP2518FD driver
IMAGE_INSTALL:append:raspberrypi-cm5-io-board = " \
    iproute2-ip \
    kernel-module-can-raw \
    kernel-module-mcp251xfd \
    kernel-module-spi-dw-mmio \
"
