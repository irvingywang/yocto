require recipes-core/images/core-image-base.bb

SUMMARY = "Raspberry Pi CM5 OS image for torque vectoring"
IMAGE_FEATURES += "ssh-server-openssh allow-root-login empty-root-password allow-empty-password"
