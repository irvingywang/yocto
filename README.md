# Torque vectoring controller image

On a Linux host with the Yocto Wrynose build dependencies installed, run these
commands in Bash from the repo root:

```bash
git submodule update --init --recursive
source ./setup-build
bitbake torque-vectoring-image
```

The setup command enters `build/` and creates its initial configuration from
the controller template. It preserves existing files in `build/conf/`. Build
artifacts are written to
`build/tmp/deploy/images/raspberrypi-cm5-io-board/`.

The CM5 uses the static Ethernet address `192.168.50.2/24` and expects its
root filesystem on `/dev/sda2`. The image permits SSH as `root` with an empty
password. Use this image on an isolated development network.
