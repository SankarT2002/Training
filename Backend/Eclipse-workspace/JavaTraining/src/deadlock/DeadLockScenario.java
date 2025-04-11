package deadlock;
class DeadLock {
	  static final String source1= "Printer";
	  static final String source2= "Scanner";
	  public static void main(String[] args) {
	    ThreadDemo1 Thread1 = new ThreadDemo1();
	    ThreadDemo2 Thread2 = new ThreadDemo2();
	    Thread1.start();
	    Thread2.start();
	  }
	  private static class ThreadDemo1 extends Thread {
	    public void run() {
	      synchronized (source1) {
	        System.out.println("Desktop "+ ": locked" + source1);
	        try {
	            Thread.sleep(1000);
	        } catch (Exception e) {
	        }
	      }
	      System.out.println("Desktop " + ": waiting for" + source2+"......");
	      synchronized (source2) {
	        System.out.println("Desktop "+ ": locked" + source2);
	        }
	      }
	    }
	  private static class ThreadDemo2 extends Thread { public void run() {
	      synchronized (source2) {
	        System.out.println("Laptop "+": locked" + source2);
	        try {
	          Thread.sleep(100);
	        } catch (Exception e) {
	        }
	      }
	      System.out.println("Laptop " + ": waiting for" + source1+"......");
	      synchronized (source1) {
	        System.out.println("Laptop "+ ": locked" + source1);
	      }
	    }
	  }
	}
