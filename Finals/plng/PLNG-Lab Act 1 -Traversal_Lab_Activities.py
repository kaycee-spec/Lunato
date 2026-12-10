class Node:
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None

def preorder(root):
    if root is None:
        return []
    return [root.value] + preorder(root.left) + preorder(root.right)

def inorder(root):
    if root is None:
        return []
    return inorder(root.left) + [root.value] + inorder(root.right)

def postorder(root):
    if root is None:
        return []
    return postorder(root.left) + postorder(root.right) + [root.value]

def insert(root, value):
    if root is None:
        return Node(value)
    if value < root.value:
        root.left = insert(root.left, value)
    elif value > root.value:
        root.right = insert(root.right, value)
    return root

def build_bst(values):
    root = None
    for value in values:
        root = insert(root, value)
    return root

def search(root, key):
    if root is None or root.value == key:
        return root
    if key < root.value:
        return search(root.left, key)
    return search(root.right, key)

def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)

def count_leaves(root):
    if root is None:
        return 0
    if root.left is None and root.right is None:
        return 1
    return count_leaves(root.left) + count_leaves(root.right)

def height(root):
    if root is None:
        return 0
    return 1 + max(height(root.left), height(root.right))

def sum_nodes(root):
    if root is None:
        return 0
    return root.value + sum_nodes(root.left) + sum_nodes(root.right)

def mirror_copy(root):
    """Return a new mirrored tree; the original is not changed."""
    if root is None:
        return None
    new_node = Node(root.value)
    new_node.left = mirror_copy(root.right)
    new_node.right = mirror_copy(root.left)
    return new_node

def show_traversals(root):
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

def read_integers(prompt):
    """Read space-separated integers; ask again if any value is invalid."""
    while True:
        try:
            return [int(t) for t in input(prompt).split()]
        except ValueError:
            print("Invalid input. Enter integers only.")

def program_1():
    print("\nProgram 1: Traverse a Given Binary Tree")
    root = Node(10)
    root.left = Node(5)
    root.right = Node(15)
    root.left.left = Node(2)
    root.left.right = Node(7)
    root.right.left = Node(12)
    root.right.right = Node(20)
    show_traversals(root)

def program_2():
    print("\nProgram 2: Build and Traverse a Binary Search Tree")
    values = [50, 30, 70, 20, 40, 60, 80, 30]
    print("Insertion list:", values)
    show_traversals(build_bst(values))

def program_3():
    print("\nProgram 3: Analyze a User Entered Search Tree")
    values = read_integers("Enter integers separated by spaces: ")
    root = build_bst(values)
    show_traversals(root)
    print("Unique nodes:", count_nodes(root))
    print("Leaf nodes:", count_leaves(root))
    print("Height:", height(root))

def program_4():
    print("\nProgram 4: Search and Traverse a Subtree")
    root = build_bst([50, 30, 70, 20, 40, 60, 80, 35, 45])
    print("Full tree")
    show_traversals(root)

    while True:
        try:
            key = int(input("Search key: "))
            break
        except ValueError:
            print("Invalid input. Enter an integer.")

    node = search(root, key)
    assert inorder(root) == [20, 30, 35, 40, 45, 50, 60, 70, 80]  
    if node is None:
        print("Value not found")
        return
    print("Subtree rooted at", key)
    show_traversals(node)
    print("Subtree node count:", count_nodes(node))
    print("Subtree sum:", sum_nodes(node))

def program_5():
    print("\nProgram 5: Mirror a Tree and Compare Traversals")
    root = build_bst([40, 20, 60, 10, 30, 50, 70, 20])
    before = (preorder(root), inorder(root), postorder(root))

    print("Original tree")
    show_traversals(root)

    mirrored = mirror_copy(root)
    print("Mirrored tree")
    show_traversals(mirrored)

    print("Inorder reversed:", inorder(mirrored) == inorder(root)[::-1])
    print("Original unchanged:",
          (preorder(root), inorder(root), postorder(root)) == before)
    print("A mirror generally reverses the usual BST ordering.")
    assert inorder(root) == [10, 20, 30, 40, 50, 60, 70]
    assert inorder(mirrored) == inorder(root)[::-1]
    assert mirror_copy(None) is None
    single = Node(99)
    single_mirror = mirror_copy(single)
    assert (preorder(single_mirror), inorder(single_mirror),
            postorder(single_mirror)) == ([99], [99], [99])
    assert mirrored is not root
PROGRAMS = {
    1: ("Traverse a Given Binary Tree", program_1),
    2: ("Build and Traverse a Binary Search Tree", program_2),
    3: ("Analyze a User Entered Search Tree", program_3),
    4: ("Search and Traverse a Subtree", program_4),
    5: ("Mirror a Tree and Compare Traversals", program_5),
}

def choose_program():
    print("\nWEEK 13 - DSA: Tree Traversal Lab Activities")
    for number, (title, _) in PROGRAMS.items():
        print(f"{number}. {title}")
    while True:
        choice = input("Which program do you want to run (1-5)? ").strip()
        if choice.isdigit() and int(choice) in PROGRAMS:
            return int(choice)
        print("Invalid choice. Enter a number from 1 to 5.")

def ask_continue():
    while True:
        answer = input("\nDo you want to continue? (Y/N): ").strip().upper()
        if answer in ("Y", "N"):
            return answer == "Y"
        print("Please enter Y or N only.")

def main():
    while True:
        PROGRAMS[choose_program()][1]()
        if not ask_continue():
            print("Program ended.")
            break

if __name__ == "__main__":
    main()