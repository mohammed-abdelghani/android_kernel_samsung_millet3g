# MSM8226 — Samsung Galaxy Tab 4 8.0 3G (millet3g, SM-T331)
# This kernel tree is focused on a single device: millet3g only.

   zreladdr-$(CONFIG_ARCH_MSM8226)	:= 0x00008000

dtb-$(CONFIG_ARCH_MSM8226)	+= msm8226-sec-millet3geur-r02.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8226-sec-millet3geur-r03.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8226-sec-millet3geur-r04.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8226-sec-millet3geur-r05.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8226-sec-millet3geur-r06.dtb
