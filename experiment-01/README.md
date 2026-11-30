# VirtualBox and Ubuntu
1. Enable hardware virtualization in BIOS/UEFI and install VirtualBox on Windows.
2. Create an Ubuntu VM with two vCPUs, RAM appropriate for the host, and a dynamically allocated VDI of at least 25 GB.
3. Attach the Ubuntu ISO under Settings → Storage, start the VM, and install Ubuntu on the virtual disk. Eject the ISO before booting the installed system.
4. Run `VBoxManage list vms` on the host and `lsb_release -a` inside Ubuntu.
5. Import the lab OpenNebula OVA via File → Import Appliance. Start it and open Sunstone at `http://localhost:9869` if the lab appliance uses that address. Use lab credentials and create a VM under Instances → VMs.
