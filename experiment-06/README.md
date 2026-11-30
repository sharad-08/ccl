# VM File Transfer
Install VirtualBox Guest Additions in both guests. Add the same host folder in each VM under Settings → Shared Folders and enable auto-mount. Add the guest user with `sudo usermod -aG vboxsf "$USER"`, log in again, and verify the file under /media/sf_shared.
For clipboard and drag-and-drop, enable Bidirectional under Devices and transfer a sample from the host.
For SCP, connect both VMs to the same Host-only network. Install openssh-server on the receiver and find its IP using `ip -br addr`. From the sender run `scp fact.c USER@RECEIVER_IP:~/` with the receiver's details. Verify with `ls -l ~/fact.c`.
In OpenNebula, select a VM under Instances, choose Migrate, and select a ready target host. Verify the VM appears on that host.
