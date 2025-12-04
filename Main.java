public class Main {

    public static void main(String[] args) {
        TicketMachine machine = new TicketMachine();

        machine.selectTicket();
        machine.insertMoney(100);
        machine.dispenseTicket();
    }
}

class TicketMachine {

    interface State {
        void selectTicket();
        void insertMoney(int amount);
        void dispenseTicket();
        void cancel();
    }

    class IdleState implements State {
        public void selectTicket() {
            System.out.println("Билет выбран. Ожидание внесения денег...");
            setState(waitingForMoney);
        }
        public void insertMoney(int amount) {
            System.out.println("Сначала выберите билет.");
        }
        public void dispenseTicket() {
            System.out.println("Недостаточно данных.");
        }
        public void cancel() {
            System.out.println("Нет активной транзакции.");
        }
    }

    class WaitingForMoneyState implements State {
        public void selectTicket() {
            System.out.println("Билет уже выбран.");
        }
        public void insertMoney(int amount) {
            if (amount >= ticketPrice) {
                System.out.println("Деньги внесены.");
                setState(moneyReceived);
            } else {
                System.out.println("Недостаточно денег.");
            }
        }
        public void dispenseTicket() {
            System.out.println("Сначала внесите деньги.");
        }
        public void cancel() {
            System.out.println("Покупка отменена.");
            setState(transactionCanceled);
        }
    }

    class MoneyReceivedState implements State {
        public void selectTicket() {
            System.out.println("Вы уже внесли деньги.");
        }
        public void insertMoney(int amount) {
            System.out.println("Деньги уже внесены.");
        }
        public void dispenseTicket() {
            System.out.println("Билет выдан.");
            setState(ticketDispensed);
        }
        public void cancel() {
            System.out.println("Покупка отменена. Деньги возвращены.");
            setState(transactionCanceled);
        }
    }

    class TicketDispensedState implements State {
        public void selectTicket() {
            System.out.println("Транзакция завершена.");
        }
        public void insertMoney(int amount) {
            System.out.println("Транзакция завершена.");
        }
        public void dispenseTicket() {
            System.out.println("Билет уже выдан.");
        }
        public void cancel() {
            System.out.println("Нечего отменять.");
        }
    }

    class TransactionCanceledState implements State {
        public void selectTicket() {
            System.out.println("Транзакция отменена.");
        }
        public void insertMoney(int amount) {
            System.out.println("Транзакция отменена.");
        }
        public void dispenseTicket() {
            System.out.println("Невозможно выдать билет.");
        }
        public void cancel() {
            System.out.println("Транзакция уже отменена.");
        }
    }

    private State idle = new IdleState();
    private State waitingForMoney = new WaitingForMoneyState();
    private State moneyReceived = new MoneyReceivedState();
    private State ticketDispensed = new TicketDispensedState();
    private State transactionCanceled = new TransactionCanceledState();

    private State currentState = idle;
    private int ticketPrice = 100;

    public void setState(State state) {
        currentState = state;
    }

    public void selectTicket() {
        currentState.selectTicket();
    }

    public void insertMoney(int amount) {
        currentState.insertMoney(amount);
    }

    public void dispenseTicket() {
        currentState.dispenseTicket();
    }

    public void cancel() {
        currentState.cancel();
    }
}
