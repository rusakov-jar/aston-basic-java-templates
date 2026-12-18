package structural;

public class Proxy {
    interface Database{
        String access(int key);
    }

    public static class RealDatabase implements Database{
        private String[] data;
        private String pswd;
        public RealDatabase(String[] data, String pswd){
            this.data = data;
            this.pswd = pswd;
        }

        @Override
        public String access(int key){
            if(key >= 0 && key < data.length){
                return data[key];
            }
            return "Запись не найдена";
        }
    }

    public static class ProxyDataBase implements Database{
        
        private RealDatabase db;
        private String sessionPswd;
        public ProxyDataBase(RealDatabase db, String pswd){
            this.db = db;
            this.sessionPswd = pswd;
        }

        @Override
        public String access(int key){
            if(sessionPswd.equals(db.pswd)){
                return db.access(key);
            }
            return "Доступ запрещён";
        }
    }

    public static void main(String[] args){
        String[] dbData = {"a", "b", "c"};
        RealDatabase rb = new RealDatabase(dbData, "admin");
        ProxyDataBase pb = new ProxyDataBase(rb, "admin");
        ProxyDataBase wrongPB = new ProxyDataBase(rb, "NaN(y)");
        System.out.println(pb.access(1));
        System.out.println(pb.access(3));
        System.out.println(wrongPB.access(1));
        System.out.println(wrongPB.access(3));
    }
}
