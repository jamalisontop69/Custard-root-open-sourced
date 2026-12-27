#!/system/bin/sh
# Tiramisu Quest 2 root setup, executed by the exploit after it gains uid 0.
# This runs in the kernel SukiSU domain: only load the module and register ksud.
# All post-module work happens through post_setup.sh in the shell root domain.
STAGE=/data/local/tmp/.tiramisu
export TIRAMISU_STAGE_DIR="$STAGE"
export TIRAMISU_STAGE_PHASE=module
echo "[tiramisu] root_setup start"
"$STAGE/tiramisu-root"
rc=$?
echo "[tiramisu] root_setup rc=$rc"
exit $rc
