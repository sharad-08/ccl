# Experiment 6 — Transfer Files Between Virtual Machines

## 6.1 Aim

Transfer files between Ubuntu VMs using shared folders and SCP, and observe VM migration in OpenNebula.

## 6.2 Requirements

Two Ubuntu VMs in VirtualBox, Guest Additions, a shared Host-only network, and two configured OpenNebula hosts for migration.

## 6.3 Theory

A shared folder exposes one host directory to both guests. SCP transfers files over SSH. VM migration moves a VM to another physical host.

| Term | Simple meaning |
|---|---|
| Guest Additions | VirtualBox tools that support shared folders and clipboard features. |
| Host-only network | A private network that connects the host and its VMs. |
| SSH | An encrypted connection to another machine. |
| SCP | Copies files using an SSH connection. |
| Migration | Moves a VM from one physical host to another. |

## 6.4 Procedure

1. **Configure a shared folder.** Install Guest Additions in both VMs. Add the same host folder as `shared` in both and enable **Auto-mount**. Add the Ubuntu user to `vboxsf` and log in again.
2. **Test VirtualBox file sharing.** Verify a sample file in `/media/sf_shared` on both VMs. Enable bidirectional clipboard and drag-and-drop to test host-to-guest transfer.
3. **Set up networking for SCP.** Connect both VMs to the same Host-only network. Install SSH on the receiving VM and note its Host-only IP. Copy the file from the sending VM.
4. **Migrate the VM in OpenNebula.** In Sunstone, select a VM, choose **Migrate**, select the target host, and check the VM’s new location.
5. **Verify SCP from both VMs.** Start SSH on the receiver, copy a file from the sender, and check the receiver’s home folder.

   On the receiving VM:

   ```bash
   sudo apt update
   sudo apt install openssh-server
   sudo systemctl enable --now ssh
   ip -br addr
   ```

   On the sending VM, run `scp fact.c student@192.168.56.102:~/` from the folder containing `fact.c`. Replace the username and IP with the receiver’s details. Verify using `ls -l ~/fact.c` on the receiver.

## 6.5 Expected Output

The shared file is visible in both VMs, SCP reaches 100%, and the migrated VM appears under the target host.

## 6.6 Result

After completing the experiment, record your actual result. Example:

> Record which transfer methods worked and whether you completed the migration.

## 6.7 Precautions

Share only the required directory, use the correct Host-only IP, and check target host capacity before migration.
