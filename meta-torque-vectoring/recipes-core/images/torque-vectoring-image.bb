require recipes-core/images/core-image-base.bb

SUMMARY = "Torque vectoring controller image for Raspberry Pi CM5"
IMAGE_FEATURES += "ssh-server-openssh allow-root-login empty-root-password allow-empty-password"
