# Experiment 1 — Install VirtualBox and Create an Ubuntu VM

## 1.1 Aim

Install VirtualBox on Windows, create an Ubuntu VM, and import the OpenNebula sandbox.

## 1.2 Requirements

Windows host, VirtualBox, Ubuntu Desktop ISO, hardware virtualization enabled, and the lab’s OpenNebula `.ova` file.

## 1.3 Theory

A hypervisor runs virtual machines. VirtualBox is a Type-2 hypervisor that runs on Windows. Windows is the host OS and Ubuntu is the guest OS. A dynamically allocated VDI grows as the guest writes data.

| Term | Simple meaning |
|---|---|
| Host OS | Windows, which runs VirtualBox. |
| Guest OS | Ubuntu, which runs inside the VM. |
| ISO | A bootable installation image. |
| OVA | A packaged virtual appliance. |
| Sunstone | OpenNebula’s web dashboard. |

## 1.4 Procedure

1. **Install VirtualBox.** Install VirtualBox and verify that hardware virtualization is enabled.
2. **Create the Ubuntu VM.** Create an Ubuntu VM with two vCPUs, suitable RAM, and a dynamically allocated virtual disk of at least 25 GB.
3. **Install Ubuntu from the ISO.** Attach the Ubuntu ISO under **Settings → Storage**, start the VM, and install Ubuntu inside the VM. Restart and eject the ISO.
4. **Import the OpenNebula sandbox.** Import the lab’s OVA using **File → Import Appliance**. Start it, open Sunstone at `http://localhost:9869` if configured by the lab, and create a VM from a template.
5. **Verify both environments.** Open a Windows Command Prompt for VirtualBox and a terminal inside Ubuntu for Ubuntu commands.

   On Windows:

   ```cmd
   VBoxManage --version
   VBoxManage list vms
   ```

   Inside Ubuntu:

   ```bash
   lsb_release -a
   uname -a
   free -h
   df -h /
   ```

## 1.5 Expected Output

VirtualBox lists the Ubuntu VM, the Ubuntu desktop opens, and Sunstone lists the VM created from the template.

## 1.6 Result

After completing the experiment, record your actual result. Example:

> Ubuntu was installed in VirtualBox, and the OpenNebula sandbox was used to create a VM.

## 1.7 Precautions

Select **Erase disk** only in the installer running inside the VM. Leave enough RAM and disk space for Windows.
