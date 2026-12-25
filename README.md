# Yocto image for TV27

1. Follow Yocto quickstart [link](https://docs.yoctoproject.org/wrynose/brief-yoctoprojectqs/)
2. Clone this repo with submodules
```bash
git submodule update --init --recursive
```
3. Build the image
```bash
source ./setup-build.sh
bitbake torque-vectoring-image
```

# Info
Login: `root` (no password)
Static IP: `192.168.50.2`
