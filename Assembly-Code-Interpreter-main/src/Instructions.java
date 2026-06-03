import java.util.ArrayList;

public class Instructions {
    private static int gitRegisterIndex(String r , int countr){
        switch(r){
            case "R0" : return 0;
            case "R1" : return 1;
            case "R2" : return 2;
            case "R3" : return 3;
            case "R4" : return 4;
            case "R5" : return 5;
            case "R6" : return 6;
            case "R7" : return 7;
            default: throw new AssemblySyntaxError("Invalid Register Name in instruction "+countr);
        }
    }

    public static void mov(ArrayList<String> instruction, int counter){}

    public static void add(ArrayList<String> instruction, int counter){}

    public static void sub(ArrayList<String> instruction, int counter){}

    public static void mul(ArrayList<String> instruction, int counter){}

    public static void div(ArrayList<String> instruction, int counter){}

    public static void and(ArrayList<String> instruction, int counter){}

    public static void or(ArrayList<String> instruction, int counter){}

    public static void xor(ArrayList<String> instruction, int counter){}

    public static void not(ArrayList<String> instruction, int counter){}

    public static void shl(ArrayList<String> instruction, int counter){}

    public static void shr(ArrayList<String> instruction, int counter){}

    public static void load(ArrayList<String> instruction, int counter){
        if (instruction.size() < 3)
            throw new AssemblySyntaxError("LOAD requires 2 operands at instruction " + counter);
        int rx = gitRegisterIndex(instruction.get(1), counter);
        int address;
        try {
            address = Integer.parseInt(instruction.get(2));
        } catch (NumberFormatException e) {
            throw new AssemblySyntaxError("Invalid memory address '" + instruction.get(2) + "' at instruction " + counter);
        }
        if (address < 0 || address > 255)
            throw new AssemblySyntaxError("Invalid memory address " + address + " at instruction " + counter);
        Main.registers[rx] = Main.memory[address];
        System.out.println("[Line " + (counter + 1) + "] LOAD " + instruction.get(1) + ", " + address + " | " + instruction.get(1) + " = " + Main.registers[rx]);
    }

    public static void store(ArrayList<String> instruction, int counter){
        if (instruction.size() < 3)
            throw new AssemblySyntaxError("STORE requires 2 operands at instruction " + counter);
        int rx = gitRegisterIndex(instruction.get(1), counter);
        int address;
        try {
            address = Integer.parseInt(instruction.get(2));
        } catch (NumberFormatException e) {
            throw new AssemblySyntaxError("Invalid memory address '" + instruction.get(2) + "' at instruction " + counter);
        }
        if (address < 0 || address > 255)
            throw new AssemblySyntaxError("Invalid memory address " + address + " at instruction " + counter);
        Main.memory[address] = Main.registers[rx];
        System.out.println("[Line " + (counter + 1) + "] STORE " + instruction.get(1) + ", " + address + " | Memory[" + address + "] = " + Main.memory[address]);
    }

    public static void cmp(ArrayList<String> instruction, int counter){
        if (instruction.size() < 3)
            throw new AssemblySyntaxError("CMP requires 2 operands at instruction " + counter);
        int rx = gitRegisterIndex(instruction.get(1), counter);
        int ry = gitRegisterIndex(instruction.get(2), counter);
        Main.Z = false;
        Main.N = false;
        if (Main.registers[rx] == Main.registers[ry])
            Main.Z = true;
        else if (Main.registers[rx] < Main.registers[ry])
            Main.N = true;
        System.out.println("[Line " + (counter + 1) + "] CMP " + instruction.get(1) + ", " + instruction.get(2) + " | Z=" + (Main.Z ? 1 : 0) + ", N=" + (Main.N ? 1 : 0));
    }

    public static void jmp(ArrayList<String> instruction, int counter){
        if (instruction.size() < 2)
            throw new AssemblySyntaxError("JMP requires a label operand at instruction " + counter);
        String labelName = instruction.get(1);
        if (!Main.labels.containsKey(labelName))
            throw new AssemblySyntaxError("Undefined label: " + labelName + " at instruction " + counter);
        Main.pc = Main.labels.get(labelName);
        System.out.println("[Line " + (counter + 1) + "] JMP " + labelName + " | Jump taken -> Line " + (Main.pc + 1));
    }

    public static void jz(ArrayList<String> instruction, int counter){
        if (instruction.size() < 2)
            throw new AssemblySyntaxError("JZ requires a label operand at instruction " + counter);
        String labelName = instruction.get(1);
        if (!Main.labels.containsKey(labelName))
            throw new AssemblySyntaxError("Undefined label: " + labelName + " at instruction " + counter);
        if (Main.Z) {
            Main.pc = Main.labels.get(labelName);
            System.out.println("[Line " + (counter + 1) + "] JZ " + labelName + " | Jump taken -> Line " + (Main.pc + 1));
        } else {
            System.out.println("[Line " + (counter + 1) + "] JZ " + labelName + " | Jump not taken");
        }
    }

    public static void jn(ArrayList<String> instruction, int counter){
        if (instruction.size() < 2)
            throw new AssemblySyntaxError("JN requires a label operand at instruction " + counter);
        String labelName = instruction.get(1);
        if (!Main.labels.containsKey(labelName))
            throw new AssemblySyntaxError("Undefined label: " + labelName + " at instruction " + counter);
        if (Main.N) {
            Main.pc = Main.labels.get(labelName);
            System.out.println("[Line " + (counter + 1) + "] JN " + labelName + " | Jump taken -> Line " + (Main.pc + 1));
        } else {
            System.out.println("[Line " + (counter + 1) + "] JN " + labelName + " | Jump not taken");
        }
    }

    public static void jnz(ArrayList<String> instruction, int counter){
        if (instruction.size() < 2)
            throw new AssemblySyntaxError("JNZ requires a label operand at instruction " + counter);
        String labelName = instruction.get(1);
        if (!Main.labels.containsKey(labelName))
            throw new AssemblySyntaxError("Undefined label: " + labelName + " at instruction " + counter);
        if (!Main.Z) {
            Main.pc = Main.labels.get(labelName);
            System.out.println("[Line " + (counter + 1) + "] JNZ " + labelName + " | Jump taken -> Line " + (Main.pc + 1));
        } else {
            System.out.println("[Line " + (counter + 1) + "] JNZ " + labelName + " | Jump not taken");
        }
    }

    public static void print(ArrayList<String> instruction, int counter){
        if (instruction.size() < 2)
            throw new AssemblySyntaxError("PRINT requires a register operand at instruction " + counter);
        int rx = gitRegisterIndex(instruction.get(1), counter);
        System.out.println("[Line " + (counter + 1) + "] PRINT " + instruction.get(1) + " | " + instruction.get(1) + " = " + Main.registers[rx]);
    }

    public static void halt(ArrayList<String> instruction, int counter){
        System.out.println("[Line " + (counter + 1) + "] HALT");
        throw new HaltException();
    }


}
