# Experiment 7 — Launch a Virtual Machine in OpenStack

## 7.1 Aim

Create a private network, launch a VM, assign a floating IP, and connect over SSH.

## 7.2 Requirements

OpenStack lab project, Horizon dashboard, a cloud image, a browser, and an SSH client.

## 7.3 Theory

Horizon is the OpenStack web dashboard. An image boots the VM, a flavor defines its resource size, and a security group controls incoming traffic. A floating IP provides access from outside the private network when routing permits.

## 7.4 Procedure

1. In Horizon, create an internal IPv4 network and subnet.
2. Create a router, set its external gateway, and attach the internal subnet.
3. Upload or select a cloud image and create or import an SSH key pair.
4. Launch an instance with the image, a suitable flavor, the internal network, and your key pair.
5. Allocate and associate a floating IP. Allow inbound SSH on TCP port 22 from the lab network.

## 7.5 Commands and Source Code

```bash
chmod 600 mykey.pem
ssh -i mykey.pem ubuntu@FLOATING_IP
uname -a
```

Replace `FLOATING_IP` with the assigned address. Use `cirros` as the username for a CirrOS image. See the [supplied lab manual](manual.txt) for the CLI alternative.

## 7.6 Expected Output

Horizon shows the instance as **Active** and **Running**. SSH opens a shell, and `uname -a` displays system details.

## 7.7 Result

After completing the experiment, record your actual result. Example:

> An OpenStack VM was launched in Horizon and accessed over SSH using its floating IP.

## 7.8 Precautions

Protect the private key and restrict SSH access to the required lab network.
