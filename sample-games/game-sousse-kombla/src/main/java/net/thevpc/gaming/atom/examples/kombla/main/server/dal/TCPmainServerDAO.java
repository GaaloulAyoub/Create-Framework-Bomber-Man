package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.ProtocolConstants;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

public class TCPmainServerDAO implements MainServerDAO {
	
	static class ClientSession () {
		int playerId;
		Socket socket;
		DataInputStream in ;
		DataOutputStream out ;
		Map <Integer, ClientServer> clients = new HashMap<>();		
		// TODO Auto-generated method stub
		

	}
	
	public void start(MainServerDAOListener listener, AppConfig properties) {
		this.listener = listener ;
		this.properties = properties;
		
		
		
		
		void startServer() {
			
			ServerSocket ss = new ServerSocket(properties.getServerPorts)
			while (true ) {
				Socket s = ss.accept();
				//n7ellou ell socket b façon non bloquante 
				new Thread(() -> processCli(s)).start();
				
			}
		}
		
		void processCli (Socket s) {
			DataInputStream in = new  DataInputStream(s.getInputStream());
			DataOutputStream out = new  DataOutputStream(s.getOutputStream());
			int c = in.readInt();
			if (c!=ProtocolConstants.CONNECT) {
				s.close();
				return ;
				
			}
			String n= in.readUTF();
			StartGameInfo sgi = listener.onRecrewPlayerforward(n);
			int[][] maze = sgi.getMaze();
			ClientSession cs = new ClientSession();
			cs.playerId = sgi.getPlayerId();
			cs.in =in;
			cs.out= out;
			cs.socket=s;
			//ClientSession.put(playerId,cs);
			out.writeInt(ProtocolConstants.OK);
			out.writeInt(playerID);
			
		}
	}
	@Override
	public void sendModelChanged(DynamicGameModel dynamicGameModel) {
		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
