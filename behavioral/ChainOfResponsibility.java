package behavioral;

public class ChainOfResponsibility {

    public abstract static class SupportHandler {
        protected SupportHandler nextHandler;

        public SupportHandler setNext(SupportHandler nextHandler) {
            this.nextHandler = nextHandler;
            return nextHandler;
        }

        protected void passToNext(int level) {
            if (nextHandler != null) {
                nextHandler.handle(level);
            } else {
                System.out.println("Заявка уровня " + level + " осталась без ответа: свободных специалистов нет.");
            }
        }

        public abstract void handle(int level);
    }

    public static class OperatorHandler extends SupportHandler {
        @Override
        public void handle(int level) {
            if (level <= 3) {
                System.out.println("Оператор: Проблема уровня " + level + " решена по скрипту.");
            } else {
                System.out.println("Оператор: Слишком сложно, переключаю на инженера...");
                passToNext(level);
            }
        }
    }

    public static class EngineerHandler extends SupportHandler {
        @Override
        public void handle(int level) {
            if (level <= 7) {
                System.out.println("Инженер: Технический сбой уровня " + level + " устранен.");
            } else {
                System.out.println("Инженер: Нужны права администратора, передаю директору...");
                passToNext(level);
            }
        }
    }

    public static class DirectorHandler extends SupportHandler {
        @Override
        public void handle(int level) {
            if (level <= 10) {
                System.out.println("Директор: Ситуация уровня " + level + " урегулирована.");
            } else {
                passToNext(level);
            }
        }
    }

    public static void main(String[] args) {
        SupportHandler operator = new OperatorHandler();
        SupportHandler engineer = new EngineerHandler();
        SupportHandler director = new DirectorHandler();

        operator.setNext(engineer).setNext(director);
        operator.handle(2);
        operator.handle(9);
        operator.handle(15);
    }
}
