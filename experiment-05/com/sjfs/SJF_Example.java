package com.sjfs; 
import java.text.DecimalFormat; 
import java.util.ArrayList; 
import java.util.Calendar; 
import java.util.Collections; 
import java.util.Comparator; 
import java.util.LinkedList; 
import java.util.List; 
import org.cloudbus.cloudsim.Cloudlet; 
import org.cloudbus.cloudsim.CloudletSchedulerSpaceShared; 
import org.cloudbus.cloudsim.Datacenter; 
import org.cloudbus.cloudsim.DatacenterBroker; 
import org.cloudbus.cloudsim.DatacenterCharacteristics; 
import org.cloudbus.cloudsim.Host; 
import org.cloudbus.cloudsim.Log; 
import org.cloudbus.cloudsim.Pe; 
import org.cloudbus.cloudsim.Storage; 
import org.cloudbus.cloudsim.UtilizationModel; 
import org.cloudbus.cloudsim.UtilizationModelFull; 
import org.cloudbus.cloudsim.Vm; 
import org.cloudbus.cloudsim.VmAllocationPolicySimple; 
import org.cloudbus.cloudsim.VmSchedulerTimeShared; 
import org.cloudbus.cloudsim.core.CloudSim; 
import org.cloudbus.cloudsim.provisioners.BwProvisionerSimple; 
import org.cloudbus.cloudsim.provisioners.PeProvisionerSimple; 
import org.cloudbus.cloudsim.provisioners.RamProvisionerSimple; 
  
/** Shortest Job First (SJF) scheduling of cloudlets on one VM in CloudSim. */ 
public class SJF_Example { 
  
    public static void main(String[] args) { 
        Log.printLine("Starting SJF scheduling example..."); 
        try { 
            // Step 1: initialise the CloudSim library 
            CloudSim.init(1, Calendar.getInstance(), false); 
  
            // Step 2: create one data center 
            Datacenter datacenter0 = createDatacenter("Datacenter_0"); 
  
            // Step 3: create the broker 
            DatacenterBroker broker = new DatacenterBroker("Broker_0"); 
            int brokerId = broker.getId(); 
  
            // Step 4: create one VM (space-shared => cloudlets run one after another) 
            List<Vm> vmList = new ArrayList<Vm>(); 
            vmList.add(new Vm(0, brokerId, 1000, 1, 512, 1000, 10000, "Xen", 
                    new CloudletSchedulerSpaceShared())); 
            broker.submitVmList(vmList); 
  
            // Step 5: create cloudlets of different lengths (MI) 
            long[] lengths = {40000, 10000, 30000, 20000, 50000}; 
            List<Cloudlet> cloudletList = new ArrayList<Cloudlet>(); 
            UtilizationModel full = new UtilizationModelFull(); 
            for (int i = 0; i < lengths.length; i++) { 
                Cloudlet c = new Cloudlet(i, lengths[i], 1, 300, 300, full, full, full); 
                c.setUserId(brokerId); 
                cloudletList.add(c); 
            } 
  
            // SJF: sort the cloudlets by length, shortest first 
            Collections.sort(cloudletList, new Comparator<Cloudlet>() { 
                public int compare(Cloudlet a, Cloudlet b) { 
                    return Long.valueOf(a.getCloudletLength()) 
                            .compareTo(Long.valueOf(b.getCloudletLength())); 
                } 
            }); 
            broker.submitCloudletList(cloudletList); 
  
            // Step 6: run the simulation and print results 
            CloudSim.startSimulation(); 
            List<Cloudlet> finished = broker.getCloudletReceivedList(); 
            CloudSim.stopSimulation(); 
            printCloudletList(finished); 
            Log.printLine("SJF_Example finished!"); 
        } catch (Exception e) { 
            e.printStackTrace(); 
            Log.printLine("The simulation terminated due to an unexpected error"); 
        } 
    } 
  
    private static Datacenter createDatacenter(String name) throws Exception { 
        List<Host> hostList = new ArrayList<Host>(); 
        List<Pe> peList = new ArrayList<Pe>(); 
        peList.add(new Pe(0, new PeProvisionerSimple(1000))); // 1000 MIPS 
  
        hostList.add(new Host(0, new RamProvisionerSimple(2048), 
                new BwProvisionerSimple(10000), 1000000, peList, 
                new VmSchedulerTimeShared(peList))); 
  
        DatacenterCharacteristics characteristics = new DatacenterCharacteristics( 
                "x86", "Linux", "Xen", hostList, 10.0, 3.0, 0.05, 0.001, 0.0); 
  
        return new Datacenter(name, characteristics, 
                new VmAllocationPolicySimple(hostList), new LinkedList<Storage>(), 0); 
    } 
  
    private static void printCloudletList(List<Cloudlet> list) { 
        String indent = "    "; 
        DecimalFormat dft = new DecimalFormat("###.##"); 
        Log.printLine(); 
        Log.printLine("========== OUTPUT =========="); 
        Log.printLine("Cloudlet ID" + indent + "STATUS" + indent + "VM ID" + indent 
                + "Length" + indent + "Start" + indent + "Finish"); 
        for (Cloudlet c : list) { 
            if (c.getCloudletStatus() == Cloudlet.SUCCESS) { 
                Log.printLine(indent + c.getCloudletId() + indent + indent + "SUCCESS" 
                        + indent + c.getVmId() + indent + c.getCloudletLength() 
                        + indent + dft.format(c.getExecStartTime()) 
                        + indent + dft.format(c.getFinishTime())); 
            } 
        } 
    } 
}
