#
# Camera blobs that aren't part of the auto-extracted set but are required
# for OplusCamera to function on pagani — pulled together during Magisk-module
# bring-up (2026-04-30) and migrated here so the running system mirrors the
# ROM build.
#
# Categories:
#   - QNN runtime + OPlus AI-boost stack (libQnnHtp*, libaiboost*) — used
#     for AI scene detection, super-text, gaze detect, beauty pipelines.
#   - AONService (always-on camera) — companion app for face unlock /
#     gesture features.
#   - Misc system_ext helper libs (libfde, libNoTopK, libPOSTPROCESS, etc.)
#     referenced by OplusCamera native code.
#
# .so files declared as cc_prebuilt_library_shared in extra-blobs.bp.
# AONService.apk declared as android_app_import in Android.bp.
# This .mk only adds the module names to PRODUCT_PACKAGES so they install.
#

# system_ext/lib64 (64-bit)
# libaiboost, libaiboost_qnn_external_delegate, libQnnHtp, libQnnHtpPrepare,
# libQnnHtpV79Stub, libQnnSystem are NOT listed here — sm8750-common already
# installs them at /odm/lib64/, which is in the linker search path for system_ext apps.
PRODUCT_PACKAGES += \
    libaiboost_jni \
    libbitmapUtil \
    libfde \
    libmemoryhelper \
    libNoTopK \
    libPOSTPROCESS \
    libQnnHtpV79Skel \
    libROTATE90PAD

# system_ext/lib (32-bit) — pagani is 64-bit-only, no 32-bit ABI; libs dropped.

# AONService (com.aiunit.aon) — INTENTIONALLY NOT INSTALLED.
# Its IntelligentSearchIndexablesProvider injects "EZ Pay" entries (China-only
# foldable payment-QR feature) into Settings search index, which AOSP Settings
# dumps into unrelated lists (Bluetooth, Wi-Fi, About phone). The companion
# AONAttentionService relied on OPlus framework hooks that EvoX doesn't have,
# so the gaze/attention features didn't work on this ROM either. Net loss
# is zero; UI is cleaner without it.
# PRODUCT_PACKAGES += AONService
