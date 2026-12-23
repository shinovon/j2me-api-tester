import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.StringItem;
import javax.microedition.midlet.MIDlet;

public class A extends MIDlet implements CommandListener {
	
	private static final boolean headless = false;
	
//	static Font smallplainfont = Font.getFont(0, 0, Font.SIZE_SMALL);
//	static Font smallboldfont = Font.getFont(0, Font.STYLE_BOLD, Font.SIZE_SMALL);

	private boolean started;
	private boolean onlySupported = true;
	private Form form;

	protected void destroyApp(boolean unconditional) {}

	protected void pauseApp() {}

	protected void startApp() {
		if (started) return;
		started = true;
		
		init();
	}
	
	void init() {
		Display display = null;
		if (!headless) {
			display = Display.getDisplay(this);
			display.setCurrent(new Form("Loading"));
			
			form = new Form("api tester v" + getAppProperty("MIDlet-Version"));
			form.addCommand(new Command("Exit", Command.EXIT, 0));
			form.addCommand(new Command("Change view", Command.SCREEN, 1));
			form.setCommandListener(this);
			
			form.append("microedition.platform: " + System.getProperty("microedition.platform") + "\n");
			
			form.append("JVM:\n");
		} else {
			System.out.println("api tester v" + getAppProperty("MIDlet-Version"));
			System.out.println("microedition.platform: " + System.getProperty("microedition.platform"));
			System.out.println("JVM:");
		}
		{
			String s;
			StringBuffer sb = new StringBuffer();
			
			if ((s = System.getProperty("java.vm.name")) != null) {
				sb.append(s).append(", ").append(System.getProperty("java.vm.vendor"));
				if ((s = System.getProperty("java.vm.version")) != null) {
					sb.append('\n').append(s);
				}
				if ((s = System.getProperty("java.vm.specification.name")) != null) {
					sb.append('\n').append(s);
				}
			} else if ((s = System.getProperty("com.ibm.oti.configuration")) != null) {
				sb.append("J9 VM, IBM (").append(s).append(')');
				if ((s = System.getProperty("java.fullversion")) != null) {
					sb.append("\n\n").append(s);
				}
			} else if ((s = System.getProperty("java.fullversion")) != null) {
				sb.append(s);
			} else if ((s = System.getProperty("com.oracle.jwc.version")) != null) {
				sb.append("OJWC v").append(s).append(", Oracle");
			} else if (checkClass("org.mozilla.internal.Sys")) {
				sb.append("PluotSorbet, Mozilla");
			} else if (checkClass("com.jblend.util.SortedVector")
					|| checkClass("com.jblend.tck.socket2http.Protocol")
					|| checkClass("com.jblend.io.j2me.resource.Protocol")
					|| checkClass("com.jblend.security.midp20.SecurityManagerImpl")
					|| checkClass("com.jblend.security.midp20.UserConfirmDialogImpl")
					|| checkClass("jp.co.aplix.cldc.io.MIDPURLChecker")
					|| checkClass("jp.co.aplix.cldc.io.j2me.http.HttpConnectionImpl")
					|| checkClass("com.jblend.extlib.Initializable")) {
				sb.append("JBlend, Aplix");
			} else if (checkClass("com.jbed.io.CharConvUTF8")
					|| checkClass("com.jbed.runtime.MemSupport")
					|| checkClass("com.jbed.midp.lcdui.GameCanvasPeer")
					|| checkClass("com.jbed.microedition.media.CoreManager")
					|| checkClass("com.jbed.runtime.Mem")
					|| checkClass("com.jbed.midp.lcdui.GameCanvas")
					|| checkClass("com.jbed.microedition.media.Core")) {
				sb.append("Jbed, Esmertec/Myriad Group");
			} else if (checkClass("com.sun.cldchi.io.ConsoleOutputStream")
					|| checkClass("com.sun.cldchi.jvm.JVM")) {
				sb.append("CLDC Hotspot Implementation, Sun");
				if (checkClass("javax.microedition.midlet.MIDletTunnelImpl")) {
					sb.append(" (phoneME)");
				} else if (checkClass("com.symbian.lcdjava.lang.SystemExtensions")) {
					sb.append(" (Symbian)");
				}
			} else if (checkClass("com.arm.cldc.mas.GlobalLock")) {
				sb.append("KVM, ARM/Sun (likely S40v6+)");
			} else if (checkClass("com.sun.kvem.DeviceConfiguration")) {
				sb.append("KVM, Sun (KVEM)");
			} else if (checkClass("com.sun.midp.Main")
					|| checkClass("com.sun.midp.main.Main")) {
				sb.append("KVM, Sun (MIDP)");
			} else if (checkClass("com.sun.midp.io.SystemOutputStream")
					|| checkClass("com.sun.midp.io.InternalConnector")
					|| checkClass("com.sun.midp.io.ConnectionBaseAdapter")) {
				sb.append("KVM, Sun (CLDC + MIDP IO)");
			} else if (checkClass("com.sun.cldc.util.j2me.CalendarImpl")
					|| checkClass("com.sun.cldc.i18n.Helper")
					|| checkClass("com.sun.cldc.io.ConsoleOutputStream")
					|| checkClass("com.sun.cldc.i18n.uclc.DefaultCaseConverter")
					|| checkClass("com.sun.kvm.io.ConsoleOutputStream")) {
				sb.append("KVM, Sun");
				sb.append(checkClass("com.symbian.lcdjava.lang.SystemExtensions") ? " (Symbian)" : " (CLDC)");
			} else if (checkClass("MahoTrans.IJavaObject")) {
				sb.append("MahoTrans");
			} else {
				sb.append("Unknown");
			}
			if ((s = System.getProperty("java.version")) != null) {
				sb.append("\nJava ").append(s).append(", ").append(System.getProperty("java.vendor"));
			}
			if ((s = System.getProperty("os.name")) != null) {
				sb.append('\n').append(s).append(' ').append(System.getProperty("os.version")).append(' ').append(System.getProperty("os.arch"));
			}
			if (headless) {
				System.out.println(sb);
			} else {
				StringItem i = new StringItem("", sb.append('\n').toString());
//				i.setFont(smallplainfont);
				form.append(i);
			}
		}
		if (headless) {
			System.out.println("API:");
		} else {
			form.append("API:\n");
		}
		
		api("Configuration", new String[] {
				"JDK 1.8", "java.util.Base64",
				"JDK 1.7", "java.util.Objects",
				"JDK 1.6", "java.util.Deque",
				"JDK 1.5", "java.lang.Enum",
				"JDK 1.4", "java.util.regex.Pattern",
				//"JDK 1.3", "java.lang.Terminator", // apparently these are available in foundation profile
				//"JDK 1.2", "java.lang.Compiler",
				//"JDK 1.0", "java.util.Observer",
				"CDC 1.1", "java.lang.CharSequence",
				"CDC 1.0", "java.lang.SecurityManager",
				"CLDC 1.1.1", "java.security.Permission",
				"CLDC 1.1", "java.lang.Float",
				"CLDC 1.0"
		});
		api("MIDP", new String[] {
				"3.0", "javax.microedition.lcdui.TabbedPane",
				"2.1", ":microedition.profiles=MIDP-2.1",
				"2.0", "javax.microedition.lcdui.Spacer",
				"1.0"
		});
		api("JSR-75 FileConnection", "javax.microedition.io.file.FileConnection");
		api("JSR-75 PIM", "javax.microedition.pim.PIM");
		api("JSR-82 Bluetooth", new String[] {
				"", ":bluetooth.api.version",
				"YES", "javax.bluetooth.LocalDevice"
		});
		api("JSR-82 OBEX", new String[] {
				"", ":obex.api.version",
				"YES", "javax.obex.HeaderSet"
		});
		api("JSR-120/JSR-205 WMA", new String[] {
				"", ":wireless.messaging.version",
				"2.0", "javax.wireless.messaging.MessagePart",
				"1.0", "javax.wireless.messaging.Message"	
		});
		api("JSR-135 MMAPI", new String[] {
				"", ":microedition.media.version",
				"YES", "javax.microedition.media.control.RecordControl",
				"Subset", "javax.microedition.media.Manager"
		});
		api("JSR-172 RPC", "javax.microedition.xml.rpc.Type");
		api("JSR-172 XML Parser", "javax.xml.parsers.SAXParser");
		api("JSR-177 APDU", new String[] {
				"", ":microedition.satsa.apdu.version",
				"YES", "javax.microedition.apdu.APDUConnection"
		});
		api("JSR-177 Crypto", new String[] {
				"", ":microedition.satsa.crypto.version",
				"YES", "javax.crypto.Cipher"
		});
		api("JSR-177 JCRMI", "javax.microedition.jcrmi.JavaCardRMIConnection");
		api("JSR-177 PKI", new String[] {
				"", ":microedition.satsa.pki.version",
				"YES", "javax.microedition.pki.UserCredentialManager"
		});
		api("JSR-179 Location", new String[] {
				"", ":microedition.location.version",
				"YES", "javax.microedition.location.Location"
		});
		api("JSR-180 SIP", new String[] {
				"", ":microedition.sip.version",
				"YES", "javax.microedition.sip.SipConnection"
		});
		api("JSR-184 M3G", new String[] {
				"", ":microedition.m3g.version",
				"YES", "javax.microedition.m3g.Node"
		});
		api("JSR-185 JTWI", new String[] {
				"", ":microedition.jtwi.version"
		});
		api("JSR-211 Content Handler", new String[] {
				"", ":microedition.chapi.version",
				"YES", "javax.microedition.content.ContentHandler"
		});
		api("JSR-226 M2G", new String[] {
				"", ":microedition.m2g.version",
				"YES", "javax.microedition.m2g.ScalableGraphics"
		});
		api("JSR-229 Payment", "javax.microedition.payment.TransactionModule");
		api("JSR-234 AMMS", new String[] {
				"", ":microedition.amms.version",
				"YES", "javax.microedition.amms.GlobalManager"
		});
		api("JSR-238 Internalization", new String[] {
				"", ":microedition.global.version",
				"YES", "javax.microedition.global.ResourceManager"
		});
		api("JSR-239 OpenGL ES", "javax.microedition.khronos.opengles.GL");
		api("JSR-248 MSA", new String[] {
				"",  ":microedition.msa.version"
		});
//		api("JSR-253 Telephony", "javax.microedition.telephony.Service");
		api("JSR-256 Sensor", new String[] {
				"", ":microedition.sensor.version",
				"YES", "javax.microedition.sensor.SensorManager"
		});
		api("JSR-257 Contactless", new String[] {
				"", ":microedition.contactless.version",
				"YES", "javax.microedition.contactless.DiscoveryManager"
		});
		api("JSR-258 Customization", new String[] {
				"", ":microedition.theme.version",
				"YES", "javax.microedition.theme.Capabilities"
		});
		api("JSR-272 Broadcast", new String[] {
				"", ":microedition.broadcast.version",
				"YES", "javax.microedition.broadcast.connection.BroadcastConnection"
		});
		api("JSR-280 XML", "javax.xml.XMLConstants");
//		api("JSR-281 IMS", "javax.microedition.ims.Service");
		api("JSR-300 DRM", "javax.microedition.drm.DRMManager");
		api("eSWT", "org.eclipse.ercp.swt.mobile.MobileShell");
		// OEM
		api("Mascot Capsule", "com.mascotcapsule.micro3d.v3.Graphics3D");
		api("Nokia UI", new String[] {
				// S60v3.2+, s40 with nokia ui v1.6+, asha
				"", ":com.nokia.mid.ui.version",
				"1.6", "com.nokia.mid.ui.VirtualKeyboard",
//				"1.4", "com.nokia.mid.ui.TextEditor",
				// S40v6+
				"1.1c", ":com.nokia.mid.ui.customfontsize",
				"1.1b", "com.nokia.mid.ui.Clipboard",
				"1.1a", ":com.nokia.mid.ui.joystick_event",
				// other
				"YES", "com.nokia.mid.ui.DeviceControl",
				"YES", "com.nokia.mid.ui.DirectGraphics"
		});
		api("Nokia Sound", "com.nokia.mid.sound.Sound");
		api("Nokia IAPInfo", "com.nokia.mid.iapinfo.IAPInfo");
		api("Nokia In-App Payment", "com.nokia.payment.NPayManager");
		api("Nokia In-App Purchase", "com.nokia.mid.payment.IAPClientPaymentManager");
		api("Nokia LocationUtil", "com.nokia.mid.location.LocationUtil");
		api("Nokia SMS", "com.nokia.mid.messaging.Message");
		api("Nokia M3D", "com.nokia.mid.m3d.M3D");
		api("PantechAudio", "com.pantech.titan.PantechAudio");
		api("Project Capuchin", new String[] {
				"", ":com.sonyericsson.capuchin.version",
				"YES", "com.sonyericsson.capuchin.FlashCanvas"
		});
		api("RIM", "net.rim.device.api.system.Application"); // TODO versions
		api("Samsung", "com.samsung.util.AudioClip");
		api("Sprint Media", "com.sprintpcs.media.Player");
		api("Vodafone 1.0", "com.vodafone.v10.system.device.DeviceControl");
		api("Vodafone 2.0", "com.vodafone.system.DeviceControl");
		api("Siemens", "com.siemens.mp.NotAllowedException"); // TODO
		api("Pigler", new String[] {
				"", ":org.pigler.api.version",
				"YES", "org.pigler.api.PiglerAPI"
		});
		// TODO other OEMs, v-appli
		// Java
		api("Java NIO", new String[] {
				"YES", "java.nio.DoubleBuffer",
				"JSR-239 subset", "java.nio.Buffer"
		});

		if (!headless) display.setCurrent(form);
	}
	
	void api(String name, String[] map) {
		boolean found = true;
		String r = null;
		int i;
		for (i = 0; i < map.length; i += 2) {
			if (map.length == i + 1) {
				r = map[i];
				break;
			}
			String t = map[i + 1];
			if (t.startsWith("!")) {
				if (!checkClass(t)) {
					r = "NO";
					found = false;
					break;
				}
			} else if (t.startsWith(":")) {
				int j;
				String p;
				if ((j = t.indexOf('=')) != -1) {
					if ((p = System.getProperty(t.substring(1, j))) != null
						&& p.indexOf(t.substring(j + 1)) != -1) {
						if ("".equals(map[i])) r = p;
						break;
					}
				} else if ((t = System.getProperty(t.substring(1))) != null) {
					if ("".equals(map[i])) r = t;
					break;
				}
			} else {
				if (checkClass(t)) break;
			}
		}
		if (i != map.length) {
			if (r == null) r = map[i];
		} else {
			r = "NO";
			found = false;
		}
		if (!found && onlySupported) return;
		if (headless) {
			System.out.println(name + ": " + r);
			return;
		}
		StringItem s = new StringItem("", name + ": " + r + "\n");
//		s.setFont(found ? smallboldfont : smallplainfont);
		form.append(s);
	}

	void api(String name, String cls) {
		boolean found = checkClass(cls);
		if (!found && onlySupported) return;
		if (headless) {
			System.out.println(name + ": " + (found ? "YES" : "NO"));
			return;
		}
		StringItem s = new StringItem("", name + ": " + (found ? "YES" : "NO") + "\n");
//		s.setFont(found ? smallboldfont : smallplainfont);
		form.append(s);
	}
	
	static boolean checkClass(String s) {
		try {
			// pluotsorbet returns null instead of throwing ClassNotFoundException
			return Class.forName(s) != null;
//		} catch (SecurityException e) {
//			return true;
		} catch (Exception e) {
			return false;
		} catch (Error e) {
			return true;
		} catch (Throwable e) {
			return false;
		}
	}

	public void commandAction(Command c, Displayable d) {
		if (c.getCommandType() == Command.EXIT) {
			notifyDestroyed();
			return;
		}
		
		onlySupported = !onlySupported;
		init();
	}

}
