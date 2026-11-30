# Experiment 7 — Launch a Virtual Machine in OpenStack

## 7.1 Aim

Create a private network, launch a VM, assign a floating IP, and connect over SSH.

## 7.2 Requirements

OpenStack lab project, Horizon dashboard, a cloud image, a browser, and an SSH client.

## 7.3 Theory

Horizon is the OpenStack web dashboard. An image boots the VM, a flavor defines its resource size, and a security group controls incoming traffic. A floating IP provides access from outside the private network when routing permits.

| Term | Simple meaning |
|---|---|
| Instance | A virtual machine in OpenStack. |
| Image | A disk template used to boot the instance. |
| Flavor | The instance’s vCPU, RAM, and disk size. |
| Key pair | The public key is added to the VM. The private key stays with the user. |
| Floating IP | An external address mapped to the instance. |
| Security group | A virtual firewall that controls incoming traffic. |

## 7.4 Procedure

1. **Create a network.** In Horizon, open **Network → Networks → Create Network**. Name it `internal` and create an IPv4 subnet such as `192.168.1.0/24`. Use the DNS settings supplied by your lab.
2. **Create a router.** Open **Network → Routers**, create `router1`, and choose the external network as the gateway. Under **Interfaces → Add Interface**, add the internal subnet. Check **Network Topology**.
3. **Create an image.** Open **Images → Create Image** and upload the lab’s Ubuntu cloud image or CirrOS image. Select **QCOW2** if that is the file format. Wait for **Active**.
4. **Create a key pair.** Under **Compute → Key Pairs**, create one and save its private key, or import your public key.
5. **Launch the VM.** Under **Compute → Instances → Launch Instance**, choose an image, flavor, internal network, and key pair. Wait for **Active** and **Running**.
6. **Assign a floating IP.** Under **Network → Floating IPs**, allocate an address from the external pool and associate it with the instance.
7. **Allow SSH.** Add an incoming TCP port 22 rule to the instance’s security group for the lab network. Add ICMP if you plan to test with ping.
8. **Connect to the instance.** From a machine that can reach the lab’s external network, run these commands.

   ```bash
   chmod 600 mykey.pem
   ssh -i mykey.pem ubuntu@FLOATING_IP
   uname -a
   ```

   Replace `FLOATING_IP` with the assigned address. Use `cirros` as the username for a CirrOS image. See the [supplied lab manual](manual.txt) for the CLI alternative.

## 7.5 Expected Output

Horizon shows the instance as **Active** and **Running**. SSH opens a shell, and `uname -a` displays system details.

## 7.6 Result

After completing the experiment, record your actual result. Example:

> An OpenStack VM was launched in Horizon and accessed over SSH using its floating IP.

## 7.7 Precautions

Protect the private key and restrict SSH access to the required lab network.
