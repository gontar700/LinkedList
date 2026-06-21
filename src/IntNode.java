public class IntNode
{
    //--- תכונות המחלקה ---
    private int value;
    private IntNode next;

    //--- בנאים ---
    public IntNode(int value, IntNode next)
    {
        this.value = value;
        this.next = next;
    }
    public IntNode(int value)
    {
        this.value = value;
        this.next = null;
    }

    //--- get - פעולת אחזור לכל תכונה ---
    public int getValue()
    {
        return this.value;
    }
    public IntNode getNext()
    {
        return this.next;
    }

    //--- set - פעולת עדכון לכל תכונה ---
    public void setValue(int value)
    {
        this.value = value;
    }
    public void setNext(IntNode next)
    {
        this.next = next;
    }

    //--- האם יש חוליה עוקבת ---
    public boolean hasNext()
    {
        return this.next != null;
    }

    //--- toString() ---
    public String toString()
    {
        return this.value+"->"+this.getNext();
    }
}
