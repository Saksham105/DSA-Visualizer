import { useState, useEffect } from 'react'
import Home from './pages/Home.jsx'
import ArrayListWorkspace from './modules/arraylist/ArrayListWorkspace.jsx'
import LinkedListWorkspace from './modules/linkedlist/LinkedListWorkspace.jsx'
import StackWorkspace from './modules/stack/StackWorkspace.jsx'
import QueueWorkspace from './modules/queue/QueueWorkspace.jsx'
import HashSetWorkspace from './modules/hashset/HashSetWorkspace.jsx'
import TreeMapWorkspace from './modules/treemap/TreeMapWorkspace.jsx'

// No React Router yet — routes between Home and a structure's workspace via
// simple state. Add real routing once a module needs deep-linking.
export default function App() {
  const [activeModule, setActiveModule] = useState(
    () => new URLSearchParams(window.location.search).get('module')
  )

  useEffect(() => {
    const titles = {
      arraylist: 'ArrayList',
      linkedlist: 'LinkedList',
      stack: 'Stack',
      queue: 'Queue',
      hashset: 'HashSet',
      treemap: 'TreeMap'
    }

    document.title = activeModule
      ? `${titles[activeModule] || 'DSA Visualiser'} | DSA Visualiser`
      : 'DSA Visualiser'

  }, [activeModule])

  const back = () => setActiveModule(null)

  const openModule = (moduleId) => {
    window.open(`?module=${moduleId}`, '_blank')
  }

  switch (activeModule) {
    case 'arraylist':
      return <ArrayListWorkspace onBack={back} />
    case 'linkedlist':
      return <LinkedListWorkspace onBack={back} />
    case 'stack':
      return <StackWorkspace onBack={back} />
    case 'queue':
      return <QueueWorkspace onBack={back} />
    case 'hashset':
      return <HashSetWorkspace onBack={back} />
    case 'treemap':
      return <TreeMapWorkspace onBack={back} />
    default:
      return <Home onSelect={openModule} />
  }
}
