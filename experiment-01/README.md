# Experiment 1 — Install VirtualBox and Create an Ubuntu VM

## 1.1 Aim

Install VirtualBox on Windows, create an Ubuntu VM, and import the OpenNebula sandbox.

## 1.2 Requirements

Windows host, VirtualBox, Ubuntu Desktop ISO, hardware virtualization enabled, and the lab’s OpenNebula `.ova` file.

## 1.3 Theory

A hypervisor runs virtual machines. VirtualBox is a Type-2 hypervisor that runs on Windows. Windows is the host OS and Ubuntu is the guest OS. A dynamically allocated VDI grows as the guest writes data.

## 1.4 Procedure

1. Install VirtualBox and verify that hardware virtualization is enabled.
2. Create an Ubuntu VM with two vCPUs, suitable RAM, and a dynamically allocated virtual disk of at least 25 GB.
3. Attach the Ubuntu ISO under **Settings → Storage**, start the VM, and install Ubuntu inside the VM. Restart and eject the ISO.
4. Import the lab’s OVA using **File → Import Appliance**. Start it, open Sunstone at `http://localhost:9869` if configured by the lab, and create a VM from a template.

## 1.5 Commands and Source Code

On Windows, run `VBoxManage list vms`. In Ubuntu, run `lsb_release -a` to check the installed release.

## 1.6 Expected Output

VirtualBox lists the Ubuntu VM, the Ubuntu desktop opens, and Sunstone lists the VM created from the template.

## 1.7 Result

After completing the experiment, record your actual result. Example:

> Ubuntu was installed in VirtualBox, and the OpenNebula sandbox was used to create a VM.

## 1.8 Precautions

Select **Erase disk** only in the installer running inside the VM. Leave enough RAM and disk space for Windows.
